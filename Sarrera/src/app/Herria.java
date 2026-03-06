package app;

public class Herria {
    private int id;
    private String izena;

    public Herria(int id, String izena) {
        this.id = id;
        this.izena = izena;
    }

    public int getId() {
        return id;
    }

    // ComboBox-ean izena bakarrik agertzeko
    @Override
    public String toString() {
        return izena;
    }
}
