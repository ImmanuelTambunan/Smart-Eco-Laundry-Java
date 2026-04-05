package src;

public class CuciSetrika extends Layanan {
    public CuciSetrika() {
        super("Cuci Setrika (Kiloan)", 7000);
    }

    @Override
    public double hitungBiaya(double berat) {
        return berat * hargaDasar;
    }
}