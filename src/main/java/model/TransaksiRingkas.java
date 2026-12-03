package main.java.model;

import javafx.beans.property.*;

public class TransaksiRingkas {
    private final LongProperty id = new SimpleLongProperty();
    private final StringProperty nota = new SimpleStringProperty();
    private final StringProperty waktu = new SimpleStringProperty();
    private final StringProperty order = new SimpleStringProperty();
    private final DoubleProperty total = new SimpleDoubleProperty();
    private final StringProperty pembayaran = new SimpleStringProperty();
    public TransaksiRingkas(long id, String n, String w, String o, double t, String p) { this.id.set(id); nota.set(n); waktu.set(w); order.set(o); total.set(t); pembayaran.set(p); }
    public long getId() { return id.get(); }
    public LongProperty idProperty() { return id; }
    public StringProperty notaProperty() { return nota; }
    public StringProperty waktuProperty() { return waktu; }
    public StringProperty orderProperty() { return order; }
    public DoubleProperty totalProperty() { return total; }
    public StringProperty pembayaranProperty() { return pembayaran; }
}
