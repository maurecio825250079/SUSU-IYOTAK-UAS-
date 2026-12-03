package main.java.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.model.MenuMinuman;

public class MenuDAO {
    public List<MenuMinuman> getAll() throws SQLException {
        List<MenuMinuman> items = new ArrayList<>();
        String sql = "SELECT id, nama, harga_tiny, harga_monster, stok FROM suk_menu ORDER BY nama";
        try (Connection c = DatabaseConnection.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            while (r.next()) items.add(new MenuMinuman(r.getLong(1), r.getString(2), r.getInt(3), r.getInt(4), r.getInt(5)));
        }
        return items;
    }

    public void addMenu(MenuMinuman menu) throws SQLException {
        if (menu == null) throw new SQLException("Data menu belum diisi.");
        String nama = menu.getNama() == null ? "" : menu.getNama().trim();
        if (nama.isEmpty()) throw new SQLException("Nama menu wajib diisi.");
        if (nama.length() > 80) throw new SQLException("Nama menu maksimal 80 karakter.");
        if (menu.getHargaTiny() < 0 || menu.getHargaMonster() < 0 || menu.getStok() < 0) {
            throw new SQLException("Harga dan stok tidak boleh bernilai negatif.");
        }

        String sql = "INSERT INTO suk_menu(nama, harga_tiny, harga_monster, stok) "
                + "VALUES(?,?,?,?) RETURNING id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, nama);
            statement.setInt(2, menu.getHargaTiny());
            statement.setInt(3, menu.getHargaMonster());
            statement.setInt(4, menu.getStok());
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) throw new SQLException("ID menu tidak berhasil dibuat.");
                menu.setId(result.getLong("id"));
            }
        } catch (SQLException error) {
            if ("23505".equals(error.getSQLState())) {
                throw new SQLException("Nama menu sudah terdaftar. Gunakan nama lain.", error);
            }
            throw error;
        }
    }

    public void addStock(String nama, int amount) throws SQLException {
        if (amount <= 0) throw new SQLException("Jumlah stok harus lebih besar dari nol.");
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement("UPDATE suk_menu SET stok=stok+? WHERE nama=?")) {
            s.setInt(1, amount); s.setString(2, nama);
            if (s.executeUpdate() != 1) throw new SQLException("Menu tidak ditemukan.");
        }
    }
    public int findPrice(String nama, String size) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement("SELECT CASE WHEN ?='M' THEN harga_monster ELSE harga_tiny END FROM suk_menu WHERE nama=? AND stok>0")) {
            s.setString(1, size); s.setString(2, nama);
            try (ResultSet r = s.executeQuery()) { if (r.next()) return r.getInt(1); }
        }
        throw new SQLException("Menu tidak tersedia atau stok habis: " + nama);
    }
}
