package main.java.model;

public class Voucher {
    private long id;
    private final String kodeVoucher;
    private final String namaVoucher;
    private final String produkGratis;
    private final long menuGratisId;
    public Voucher(long id, String kode, String nama, String gratis, long menuGratisId) {
        this.id = id; kodeVoucher = kode; namaVoucher = nama; produkGratis = gratis; this.menuGratisId = menuGratisId;
    }
    public Voucher(String kode, String nama, String gratis) { this(0, kode, nama, gratis, 0); }
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getKodeVoucher() { return kodeVoucher; }
    public String getNamaVoucher() { return namaVoucher; }
    public String getProdukGratis() { return produkGratis; }
    public long getMenuGratisId() { return menuGratisId; }
    @Override public String toString() { return namaVoucher; }
}
