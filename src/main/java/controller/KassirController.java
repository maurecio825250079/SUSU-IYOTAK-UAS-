package main.java.controller;

import java.sql.SQLException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.print.PrinterJob;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Window;
import main.java.database.MenuDAO;
import main.java.database.PenjualanDAO;
import main.java.model.*;

public class KassirController {
    @FXML private TableView<MenuMinuman> menuTable;
    @FXML private TableColumn<MenuMinuman,String> menuNameColumn;
    @FXML private TableColumn<MenuMinuman,Number> tinyColumn, monsterColumn, stockColumn;
    @FXML private ComboBox<MenuMinuman> menuChoice;
    @FXML private ComboBox<String> sizeChoice, sugarChoice, iceChoice, orderChoice, paymentChoice;
    @FXML private TextField quantityField, stockAddField;
    @FXML private TextField newMenuNameField, newMenuTinyPriceField, newMenuMonsterPriceField, newMenuStockField;
    @FXML private CheckBox voucherCheck;
    @FXML private TableView<Minuman> cartTable;
    @FXML private TableColumn<Minuman,String> cartItemColumn;
    @FXML private TableColumn<Minuman,Number> cartQtyColumn, cartSubtotalColumn;
    @FXML private Label subtotalLabel, taxLabel, totalLabel, userLabel, statusLabel;
    @FXML private TextArea receiptArea;
    @FXML private ImageView qrCodeImage;
    @FXML private VBox receiptPreviewBox;
    @FXML private TableView<TransaksiRingkas> historyTable;
    @FXML private TableColumn<TransaksiRingkas,String> notaColumn, timeColumn, orderColumn, payColumn;
    @FXML private TableColumn<TransaksiRingkas,Number> totalColumn;

    private final MenuDAO menuDAO = new MenuDAO();
    private final PenjualanDAO penjualanDAO = new PenjualanDAO();
    private final ObservableList<MenuMinuman> menuItems = FXCollections.observableArrayList();
    private final ObservableList<Minuman> cartItems = FXCollections.observableArrayList();

    @FXML public void initialize() {
        userLabel.setText("Kasir: " + LoginController.getCurrentUser());
        sizeChoice.setItems(FXCollections.observableArrayList("T - Tiny", "M - Monster")); sizeChoice.getSelectionModel().selectFirst();
        sugarChoice.setItems(FXCollections.observableArrayList("Extra", "Normal", "Less", "No")); sugarChoice.getSelectionModel().select(1);
        iceChoice.setItems(FXCollections.observableArrayList("Extra", "Normal", "Less", "No")); iceChoice.getSelectionModel().select(1);
        orderChoice.setItems(FXCollections.observableArrayList("Take Away (TA)", "Dine In (DI)")); orderChoice.getSelectionModel().selectFirst();
        paymentChoice.setItems(FXCollections.observableArrayList("QRIS / Digital", "Debit Card", "Tunai / Cash")); paymentChoice.getSelectionModel().selectFirst();
        menuNameColumn.setCellValueFactory(new PropertyValueFactory<>("nama"));
        tinyColumn.setCellValueFactory(new PropertyValueFactory<>("hargaTiny")); monsterColumn.setCellValueFactory(new PropertyValueFactory<>("hargaMonster")); stockColumn.setCellValueFactory(new PropertyValueFactory<>("stok"));
        cartItemColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().toString()));
        cartQtyColumn.setCellValueFactory(new PropertyValueFactory<>("jumlah"));
        cartSubtotalColumn.setCellValueFactory(c -> new javafx.beans.property.SimpleDoubleProperty(c.getValue().hitungSubtotal()));
        notaColumn.setCellValueFactory(new PropertyValueFactory<>("nota")); timeColumn.setCellValueFactory(new PropertyValueFactory<>("waktu"));
        orderColumn.setCellValueFactory(new PropertyValueFactory<>("order")); totalColumn.setCellValueFactory(new PropertyValueFactory<>("total")); payColumn.setCellValueFactory(new PropertyValueFactory<>("pembayaran"));
        menuTable.setItems(menuItems); menuChoice.setItems(menuItems); cartTable.setItems(cartItems);
        refreshMenu(); refreshHistory(); updateTotals();
    }

    @FXML private void refreshMenu() {
        try { menuItems.setAll(menuDAO.getAll()); statusLabel.setText("Menu tersambung ke database."); }
        catch (SQLException e) { showError("Database menu", e.getMessage()); statusLabel.setText("Database belum siap. Jalankan skema database."); }
    }

    @FXML private void handleAddMenu() {
        String nama = newMenuNameField.getText() == null ? "" : newMenuNameField.getText().trim();
        if (nama.isEmpty()) {
            showError("Data menu belum lengkap", "Isi nama menu terlebih dahulu.");
            newMenuNameField.requestFocus();
            return;
        }

        try {
            int hargaTiny = parseNonNegativeInt(newMenuTinyPriceField.getText(), "Harga Tiny");
            int hargaMonster = parseNonNegativeInt(newMenuMonsterPriceField.getText(), "Harga Monster");
            int stok = parseNonNegativeInt(newMenuStockField.getText(), "Stok awal");
            MenuMinuman menu = new MenuMinuman(0, nama, hargaTiny, hargaMonster, stok);
            menuDAO.addMenu(menu);

            newMenuNameField.clear();
            newMenuTinyPriceField.clear();
            newMenuMonsterPriceField.clear();
            newMenuStockField.clear();
            refreshMenu();
            menuTable.getSelectionModel().select(menuItems.stream()
                    .filter(item -> item.getId() == menu.getId())
                    .findFirst().orElse(null));
            statusLabel.setText("Menu " + nama + " berhasil ditambahkan.");
        } catch (IllegalArgumentException error) {
            showError("Input menu tidak valid", error.getMessage());
        } catch (SQLException error) {
            showError("Gagal menambahkan menu", error.getMessage());
        }
    }

    private int parseNonNegativeInt(String text, String fieldName) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(fieldName + " wajib diisi.");
        }
        try {
            int value = Integer.parseInt(text.trim());
            if (value < 0) throw new IllegalArgumentException(fieldName + " tidak boleh negatif.");
            return value;
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException(fieldName + " harus berupa bilangan bulat.");
        }
    }

    @FXML private void handleAddStock() {
        MenuMinuman selected=menuTable.getSelectionModel().getSelectedItem();
        if(selected==null){showError("Pilih menu","Pilih menu dari tabel terlebih dahulu.");return;}
        try { menuDAO.addStock(selected.getNama(),Integer.parseInt(stockAddField.getText().trim())); stockAddField.clear(); refreshMenu(); }
        catch(Exception e){showError("Gagal tambah stok",e.getMessage());}
    }
    @FXML private void handleAddToCart() {
        MenuMinuman item=menuChoice.getValue();
        try {
            if(item==null) throw new IllegalArgumentException("Pilih minuman.");
            int qty=Integer.parseInt(quantityField.getText().trim()); if(qty<1) throw new IllegalArgumentException("Jumlah harus minimal satu.");
            String size=sizeChoice.getValue().startsWith("M")?"M":"T";
            int price=size.equals("M")?item.getHargaMonster():item.getHargaTiny();
            if(item.getStok()<qty) throw new IllegalArgumentException("Stok tidak cukup. Stok saat ini: " + item.getStok());
            cartItems.add(new Minuman(item.getId(),item.getNama(),price,qty,size,sugarChoice.getValue(),iceChoice.getValue(),false));
            quantityField.clear(); updateTotals();
        } catch(Exception e){showError("Tidak bisa menambah pesanan",e.getMessage());}
    }
    @FXML private void handleRemoveCartItem(){Minuman selected=cartTable.getSelectionModel().getSelectedItem();if(selected!=null)cartItems.remove(selected);updateTotals();}
    private void updateTotals(){double subtotal=cartItems.stream().mapToDouble(Produk::hitungSubtotal).sum();double tax=Math.round(subtotal*.10);subtotalLabel.setText(String.format("Rp %,.0f",subtotal));taxLabel.setText(String.format("Rp %,.0f",tax));totalLabel.setText(String.format("Rp %,.0f",subtotal+tax));}

    @FXML private void handlePreviewReceipt(){try{Penjualan sale=buildSale();sale.setNomorNota("PREVIEW");sale.hitungPajak();showReceipt(sale);}catch(Exception e){showError("Struk",e.getMessage());}}
    @FXML private void handleSaveSale(){
        try {
            Penjualan sale=buildSale(); String nota=penjualanDAO.save(sale); sale.setNomorNota(nota); showReceipt(sale);
            cartItems.clear(); voucherCheck.setSelected(false); updateTotals(); refreshMenu(); refreshHistory(); statusLabel.setText("Transaksi " + nota + " tersimpan.");
        } catch(Exception e){showError("Transaksi gagal disimpan",e.getMessage());}
    }
    private Penjualan buildSale() {
        if(cartItems.isEmpty()) throw new IllegalArgumentException("Keranjang masih kosong.");
        Penjualan sale=new Penjualan(); sale.setJenisOrder(orderChoice.getValue());
        sale.setKasir(LoginController.getCurrentUser());
        for(Minuman m:cartItems) sale.addProduk(new Minuman(m.getId(),m.getNamaProduk(),m.getHarga(),m.getJumlah(),m.getUkuran(),m.getLevelGula(),m.getLevelEs(),false));
        if(voucherCheck.isSelected()){
            MenuMinuman free=menuItems.stream().filter(m->m.getNama().equalsIgnoreCase("Darmi Plain")).findFirst().orElse(null);
            if(free==null||free.getStok()<1)throw new IllegalArgumentException("Stok Darmi Plain untuk voucher sedang habis.");
            sale.addVoucher(new Voucher("FREE-PLAIN","Promo Gratis Darmi Plain","Darmi Plain (T)"));
            sale.addProduk(new Minuman(free.getId(),"Darmi Plain",0,1,"T",sugarChoice.getValue(),iceChoice.getValue(),true));
        }
        String method=paymentChoice.getValue();
        sale.setPaymentMethod(method.startsWith("QRIS")?new PaymentMethod("QRIS","Digital Wallet / M-Banking"):method.startsWith("Debit")?new PaymentMethod("Debit","Mesin EDC"):new PaymentMethod("Tunai","Cash"));
        sale.hitungPajak(); return sale;
    }
    @FXML private void refreshHistory(){try{historyTable.setItems(FXCollections.observableArrayList(penjualanDAO.recent()));}catch(SQLException e){showError("Riwayat transaksi",e.getMessage());}}
    private void showReceipt(Penjualan sale) throws WriterException {
        receiptArea.setText(sale.cetakStruk());
        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.CHARACTER_SET, StandardCharsets.UTF_8.name());
        String qrText = "SUK IYOTAK | No Nota: " + sale.getNomorNota()
                + " | Waktu: " + sale.getWaktu()
                + " | Total: Rp " + String.format("%.0f", sale.getTotal())
                + " | Pembayaran: " + sale.getPaymentMethod();
        BitMatrix matrix = new QRCodeWriter().encode(qrText, BarcodeFormat.QR_CODE, 220, 220, hints);
        WritableImage image = new WritableImage(matrix.getWidth(), matrix.getHeight());
        for (int x = 0; x < matrix.getWidth(); x++) {
            for (int y = 0; y < matrix.getHeight(); y++) {
                image.getPixelWriter().setColor(x, y, matrix.get(x, y) ? Color.BLACK : Color.WHITE);
            }
        }
        qrCodeImage.setImage(image);
    }

    @FXML private void handlePrintReceipt(){
        if(receiptArea.getText().isBlank()){
            handlePreviewReceipt();
            if(receiptArea.getText().isBlank()) return;
        }

        try {
            PrinterJob job = PrinterJob.createPrinterJob();
            if (job == null) {
                showError("Printer tidak tersedia", "Tidak ada printer yang terdeteksi. Sambungkan printer atau instal driver printer, lalu coba lagi.");
                return;
            }

            Window owner = receiptPreviewBox.getScene() == null
                    ? null
                    : receiptPreviewBox.getScene().getWindow();
            if (!job.showPrintDialog(owner)) {
                job.cancelJob();
                return;
            }

            job.getJobSettings().setJobName("Struk Suk Iyotak");
            if (!job.printPage(receiptPreviewBox)) {
                job.cancelJob();
                showError("Gagal mencetak", "Struk tidak berhasil dikirim ke printer. Periksa status dan koneksi printer.");
                return;
            }

            if (!job.endJob()) {
                showError("Gagal mencetak", "Windows tidak dapat menyelesaikan pekerjaan cetak. Periksa antrean printer.");
            }
        } catch (Exception e) {
            showError("Gagal mencetak", e.getMessage() == null ? e.toString() : e.getMessage());
        }
    }
    @FXML private void handleLogout(){try{javafx.scene.Parent root=javafx.fxml.FXMLLoader.load(getClass().getResource("/main/resources/login_form.fxml"));javafx.stage.Stage s=(javafx.stage.Stage)userLabel.getScene().getWindow();s.setScene(new javafx.scene.Scene(root,440,360));s.setTitle("Suk Iyotak | Login");}catch(Exception e){showError("Logout",e.getMessage());}}
    private void showError(String title,String message){Alert a=new Alert(Alert.AlertType.INFORMATION);a.setTitle(title);a.setHeaderText(null);a.setContentText(message);a.showAndWait();}
}
