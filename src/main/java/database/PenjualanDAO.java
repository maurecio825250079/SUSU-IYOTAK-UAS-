package main.java.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import main.java.model.Minuman;
import main.java.model.Penjualan;
import main.java.model.TransaksiRingkas;
import main.java.model.Voucher;

public class PenjualanDAO {
    public String save(Penjualan sale) throws SQLException {
        if (sale.getListProduk().isEmpty()) throw new SQLException("Keranjang masih kosong.");
        if (sale.getPaymentMethod() == null) throw new SQLException("Metode pembayaran belum dipilih.");

        String nota;
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                LocalDateTime now = LocalDateTime.now();
                long sequence;
                try (Statement statement = connection.createStatement();
                     ResultSet result = statement.executeQuery("SELECT nextval('suk_penjualan_nota_seq')")) {
                    result.next();
                    sequence = result.getLong(1);
                }
                nota = "SI-" + now.format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "-" + String.format("%04d", sequence);
                sale.setNomorNota(nota);
                sale.setWaktu(now);
                sale.hitungPajak();

                String insertSale = "INSERT INTO suk_penjualan "
                        + "(nomor_nota,waktu,nama_toko,lokasi_toko,alamat_toko,kasir,jenis_order,subtotal,pajak,pembulatan,total) "
                        + "VALUES(?,?,?,?,?,?,?,?,?,?,?)";
                try (PreparedStatement statement = connection.prepareStatement(insertSale, Statement.RETURN_GENERATED_KEYS)) {
                    statement.setString(1, nota);
                    statement.setTimestamp(2, Timestamp.valueOf(now));
                    statement.setString(3, sale.getNamaToko());
                    statement.setString(4, sale.getLokasiToko());
                    statement.setString(5, sale.getAlamatToko());
                    statement.setString(6, sale.getKasir());
                    statement.setString(7, sale.getJenisOrder());
                    statement.setDouble(8, sale.getSubtotal());
                    statement.setDouble(9, sale.getPajak());
                    statement.setDouble(10, sale.getPembulatan());
                    statement.setDouble(11, sale.getTotal());
                    statement.executeUpdate();
                    try (ResultSet keys = statement.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("ID penjualan tidak terbentuk.");
                        sale.setId(keys.getLong(1));
                        sale.setNoUrut(sale.getId());
                    }
                }

                savePaymentMethod(connection, sale);
                saveDetailsAndConsumeStock(connection, sale);
                saveVouchers(connection, sale);
                connection.commit();
            } catch (SQLException | RuntimeException error) {
                connection.rollback();
                throw error;
            } finally {
                connection.setAutoCommit(true);
            }
        }
        return nota;
    }

    private void savePaymentMethod(Connection connection, Penjualan sale) throws SQLException {
        String sql = "INSERT INTO suk_payment_method(penjualan_id,nama_metode,penyedia) VALUES(?,?,?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setLong(1, sale.getId());
            statement.setString(2, sale.getPaymentMethod().getNamaMetode());
            statement.setString(3, sale.getPaymentMethod().getPenyedia());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) sale.getPaymentMethod().setId(keys.getLong(1));
            }
        }
    }

    private void saveDetailsAndConsumeStock(Connection connection, Penjualan sale) throws SQLException {
        String insertDetail = "INSERT INTO suk_detail_penjualan "
                + "(penjualan_id,menu_id,nama_minuman,ukuran,level_gula,level_es,jumlah,harga,gratis) "
                + "VALUES(?,?,?,?,?,?,?,?,?)";
        String consumeStock = "UPDATE suk_menu SET stok=stok-? WHERE id=? AND stok>=?";
        try (PreparedStatement detail = connection.prepareStatement(insertDetail);
             PreparedStatement stock = connection.prepareStatement(consumeStock)) {
            for (Minuman item : sale.getListProduk()) {
                detail.setLong(1, sale.getId());
                detail.setLong(2, item.getId());
                detail.setString(3, item.getNamaProduk());
                detail.setString(4, item.getUkuran());
                detail.setString(5, item.getLevelGula());
                detail.setString(6, item.getLevelEs());
                detail.setInt(7, item.getJumlah());
                detail.setDouble(8, item.getHarga());
                detail.setBoolean(9, item.isGratis());
                detail.addBatch();

                stock.setInt(1, item.getJumlah());
                stock.setLong(2, item.getId());
                stock.setInt(3, item.getJumlah());
                stock.addBatch();
            }
            detail.executeBatch();
            for (int count : stock.executeBatch()) {
                if (count == 0) throw new SQLException("Stok berubah atau tidak mencukupi. Muat ulang menu.");
            }
        }
    }

    private void saveVouchers(Connection connection, Penjualan sale) throws SQLException {
        String sql = "INSERT INTO suk_penjualan_voucher(penjualan_id,voucher_id) "
                + "SELECT ?, id FROM suk_voucher WHERE kode=?";
        for (Voucher voucher : sale.getListVoucher()) {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setLong(1, sale.getId());
                statement.setString(2, voucher.getKodeVoucher());
                if (statement.executeUpdate() != 1) throw new SQLException("Voucher tidak ditemukan: " + voucher.getKodeVoucher());
            }
        }
    }

    public List<TransaksiRingkas> recent() throws SQLException {
        List<TransaksiRingkas> rows = new ArrayList<>();
        String sql = "SELECT p.id,p.nomor_nota,to_char(p.waktu,'DD/MM/YYYY HH24:MI'),p.jenis_order,p.total, "
                + "COALESCE(pm.nama_metode,'-') FROM suk_penjualan p "
                + "LEFT JOIN suk_payment_method pm ON pm.penjualan_id=p.id "
                + "ORDER BY p.waktu DESC LIMIT 100";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            while (result.next()) {
                rows.add(new TransaksiRingkas(result.getLong(1), result.getString(2), result.getString(3),
                        result.getString(4), result.getDouble(5), result.getString(6)));
            }
        }
        return rows;
    }
}
