package main.java.model;

public class PaymentMethod {
    private long id;
    private String namaMetode;
    private String penyedia;
    public PaymentMethod(long id, String namaMetode, String penyedia) { this.id = id; this.namaMetode = namaMetode; this.penyedia = penyedia; }
    public PaymentMethod(String namaMetode, String penyedia) { this(0, namaMetode, penyedia); }
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNamaMetode() { return namaMetode; }
    public String getPenyedia() { return penyedia; }
    @Override public String toString() { return penyedia == null || penyedia.isBlank() ? namaMetode : namaMetode + " (" + penyedia + ")"; }
}
