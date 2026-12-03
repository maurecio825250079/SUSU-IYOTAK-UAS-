package main.java.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class MenuMinuman {
    private final LongProperty id = new SimpleLongProperty();
    private final StringProperty nama = new SimpleStringProperty();
    private final IntegerProperty hargaTiny = new SimpleIntegerProperty();
    private final IntegerProperty hargaMonster = new SimpleIntegerProperty();
    private final IntegerProperty stok = new SimpleIntegerProperty();

    public MenuMinuman(long id, String nama, int tiny, int monster, int stok) {
        setId(id); setNama(nama); setHargaTiny(tiny); setHargaMonster(monster); setStok(stok);
    }
    public LongProperty idProperty() { return id; }
    public long getId() { return id.get(); }
    public void setId(long value) { id.set(value); }
    public StringProperty namaProperty() { return nama; }
    public String getNama() { return nama.get(); }
    public void setNama(String v) { nama.set(v); }
    public IntegerProperty hargaTinyProperty() { return hargaTiny; }
    public int getHargaTiny() { return hargaTiny.get(); }
    public void setHargaTiny(int v) { hargaTiny.set(v); }
    public IntegerProperty hargaMonsterProperty() { return hargaMonster; }
    public int getHargaMonster() { return hargaMonster.get(); }
    public void setHargaMonster(int v) { hargaMonster.set(v); }
    public IntegerProperty stokProperty() { return stok; }
    public int getStok() { return stok.get(); }
    public void setStok(int v) { stok.set(v); }
    @Override public String toString() { return getNama() + " (stok: " + getStok() + ")"; }
}
