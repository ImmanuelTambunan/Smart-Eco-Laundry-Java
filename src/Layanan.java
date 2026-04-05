package src;

/**
 * Abstract Class Layanan
 * Berperan sebagai blueprint (cetak biru) untuk semua jenis layanan laundry.
 * Abstract class tidak bisa dibuat objeknya secara langsung (instansiasi).
 */
public abstract class Layanan {
    // Atribut yang akan diwariskan ke semua anak (Inheritance)
    protected String nama;
    protected double hargaDasar;

    // Konstruktor untuk inisialisasi nama dan harga dari anak kelas
    public Layanan(String nama, double hargaDasar) {
        this.nama = nama;
        this.hargaDasar = hargaDasar;
    }

    /**
     * Method Abstract: hitungBiaya
     * Method ini tidak punya isi (body) karena setiap layanan (Kiloan vs Satuan)
     * punya logika hitung yang berbeda. Anak kelas WAJIB meng-override ini.
     */
    public abstract double hitungBiaya(double input);

    /**
     * Method Konkrit: cetakStruk
     * Method ini sudah punya isi dan akan digunakan oleh semua anak kelas 
     * untuk menampilkan output yang seragam dan rapi.
     */
    public void cetakStruk(double input) {
        System.out.println("\n------------------------------------------");
        System.out.println("         STRUK SMART ECO-LAUNDRY         ");
        System.out.println("------------------------------------------");
        System.out.println("Layanan      : " + this.nama);
        System.out.println("Harga/Satuan : Rp " + (int)this.hargaDasar);
        System.out.println("Jumlah/Berat : " + input);
        System.out.println("------------------------------------------");
        
        // Memanggil hitungBiaya() yang sudah di-override oleh anak kelas
        double total = hitungBiaya(input);
        
        System.out.println("Total Biaya  : Rp " + (int)total);
        System.out.println("------------------------------------------\n");
    }
}