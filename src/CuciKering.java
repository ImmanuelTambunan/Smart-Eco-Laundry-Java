package src;

public class CuciKering extends Layanan {
    public CuciKering() {
        super("Cuci Kering (Kiloan)", 5000);
    }

    @Override
    public double hitungBiaya(double berat) {
        return berat * hargaDasar;
    }
}