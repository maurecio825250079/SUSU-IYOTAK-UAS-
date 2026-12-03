package main.java.model;

public class Minuman extends Produk {
    private String ukuran;
    private String levelGula;
    private String levelEs;
    private boolean gratis;

    public Minuman(long menuId, String nama, double harga, int jumlah, String ukuran, String gula, String es, boolean gratis) {
        super(menuId, nama, harga, jumlah, 0);
        this.ukuran = ukuran;
        this.levelGula = gula;
        this.levelEs = es;
        this.gratis = gratis;
    }
    public Minuman(String nama, double harga, int jumlah, String ukuran, String gula, String es, boolean gratis) {
        this(0, nama, harga, jumlah, ukuran, gula, es, gratis);
    }
    public String getUkuran() { return ukuran; }
    public String getLevelGula() { return levelGula; }
    public String getLevelEs() { return levelEs; }
    public boolean isGratis() { return gratis; }
    public void setUkuran(String value) { ukuran = value; }
    public void setLevelGula(String value) { levelGula = value; }
    public void setLevelEs(String value) { levelEs = value; }
    public void setGratis(boolean value) { gratis = value; }
    @Override public String getJenisProduk() { return "Minuman"; }
    @Override public String toString() { return getNamaProduk() + " " + ukuran + " (" + levelGula + " gula, " + levelEs + " es)"; }
}
