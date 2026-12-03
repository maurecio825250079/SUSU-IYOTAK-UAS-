package main.java.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Penjualan implements CetakStruk {
    private long id;
    private String nomorNota;
    private LocalDateTime waktu = LocalDateTime.now();
    private long noUrut;
    private String namaToko = "SUK IYOTAK";
    private String lokasiToko = "SUK IYOTAK | T-Space Universitas Tarumanagara";
    private String alamatToko = "Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat";
    private String kasir;
    private String jenisOrder;
    private final List<Minuman> listProduk = new ArrayList<>();
    private final List<Voucher> listVoucher = new ArrayList<>();
    private PaymentMethod paymentMethod;
    private double subtotal;
    private double pajak;
    private double pembulatan;
    private double total;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNomorNota() { return nomorNota; }
    public void setNomorNota(String nomorNota) { this.nomorNota = nomorNota; }
    public LocalDateTime getWaktu() { return waktu; }
    public void setWaktu(LocalDateTime waktu) { this.waktu = waktu; }
    public long getNoUrut() { return noUrut; }
    public void setNoUrut(long noUrut) { this.noUrut = noUrut; }
    public String getNamaToko() { return namaToko; }
    public void setNamaToko(String namaToko) { this.namaToko = namaToko; }
    public String getLokasiToko() { return lokasiToko; }
    public void setLokasiToko(String lokasiToko) { this.lokasiToko = lokasiToko; }
    public String getAlamatToko() { return alamatToko; }
    public void setAlamatToko(String alamatToko) { this.alamatToko = alamatToko; }
    public String getKasir() { return kasir; }
    public void setKasir(String kasir) { this.kasir = kasir; }
    public String getJenisOrder() { return jenisOrder; }
    public void setJenisOrder(String jenisOrder) { this.jenisOrder = jenisOrder; }
    public List<Minuman> getListProduk() { return listProduk; }
    public List<Voucher> getListVoucher() { return listVoucher; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public double getSubtotal() { return subtotal; }
    public double getPajak() { return pajak; }
    public double getPembulatan() { return pembulatan; }
    public double getTotal() { return total; }

    public double hitungSubtotal() {
        subtotal = listProduk.stream().mapToDouble(Produk::hitungSubtotal).sum();
        return subtotal;
    }

    public double hitungTotal() {
        total = subtotal + pajak + pembulatan;
        return total;
    }

    public void hitungPajak() {
        pajak = Math.round(hitungSubtotal() * 0.10);
        hitungTotal();
    }

    public void addProduk(Minuman produk) { listProduk.add(produk); }
    public void addVoucher(Voucher voucher) { listVoucher.add(voucher); }

    @Override
    public String cetakStruk() {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        StringBuilder out = new StringBuilder();
        out.append("===============================================\n")
           .append("                 ").append(namaToko).append("\n")
           .append("        ").append(lokasiToko).append("\n")
           .append(alamatToko).append("\n")
           .append("===============================================\n")
           .append("No Nota      : ").append(nomorNota == null ? "PREVIEW" : nomorNota).append('\n')
           .append("Waktu        : ").append(waktu.format(dateFormat)).append('\n')
           .append("No Urut      : ").append(noUrut == 0 ? "-" : noUrut).append('\n')
           .append("Order        : SMD T-Space\n")
           .append("Kasir        : ").append(kasir == null ? "iyotak" : kasir).append('\n')
           .append("Jenis Order  : ").append(jenisOrder).append('\n')
           .append("-----------------------------------------------\n");

        for (Minuman item : listProduk) {
            String label = item.getNamaProduk() + " " + item.getUkuran() + (item.isGratis() ? " (FREE)" : "");
            out.append(String.format("%-30s x%-2d Rp %,10.0f%n", label, item.getJumlah(), item.hitungSubtotal()));
            out.append("  + ").append(item.getLevelGula()).append(" Sugar\n")
               .append("  + ").append(item.getLevelEs()).append(" Ice\n");
        }

        for (Voucher voucher : listVoucher) {
            out.append("Voucher PROMO ").append(voucher.getKodeVoucher()).append(" FREE ")
               .append(voucher.getProdukGratis()).append("\n");
        }

        out.append("-----------------------------------------------\n")
           .append(String.format("Subtotal      : Rp %,10.0f%n", subtotal))
           .append(String.format("Pajak         : Rp %,10.0f%n", pajak))
           .append(String.format("Pembulatan    : Rp %,10.0f%n", pembulatan))
           .append(String.format("Total         : Rp %,10.0f%n", total))
           .append("-----------------------------------------------\n");

        if (paymentMethod != null) {
            out.append("Metode        : ").append(paymentMethod.getNamaMetode()).append('\n')
               .append("Penyedia      : ").append(paymentMethod.getPenyedia()).append('\n');
        }
        out.append(String.format("TOTAL BAYAR   : Rp %,10.0f%n", total))
           .append("\n      Scan QR untuk melihat rincian struk\n")
           .append("             Terima kasih\n")
           .append("===============================================\n");
        return out.toString();
    }
}
