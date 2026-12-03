package main.java.model;

/** Abstract parent for products that can be added to a sale. */
public abstract class Produk {
    private long id;
    private String namaProduk;
    private double harga;
    private int jumlah;
    private int stok;

    protected Produk(long id, String namaProduk, double harga, int jumlah, int stok) {
        this.id = id;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.jumlah = jumlah;
        this.stok = stok;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNamaProduk() { return namaProduk; }
    public void setNamaProduk(String namaProduk) { this.namaProduk = namaProduk; }
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
    public double hitungSubtotal() { return harga * jumlah; }
    public abstract String getJenisProduk();
}
