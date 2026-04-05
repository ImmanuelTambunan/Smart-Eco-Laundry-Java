package src;

public class DryCleaning extends Layanan {
    public DryCleaning() {
        super("Dry Cleaning (Satuan)", 25000);
    }

    @Override
    public double hitungBiaya(double jumlahItem) {
        // Biaya dasar per item + Biaya chemical tetap Rp 5000
        return (jumlahItem * hargaDasar) + 5000;
    }
}