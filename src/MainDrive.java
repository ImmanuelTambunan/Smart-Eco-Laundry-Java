package src;
import java.util.Scanner;

public class MainDrive {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Layanan layananAktif = null;

        System.out.println("=== SISTEM DIGITAL ECO-LAUNDRY PAK BUDI ===");
        System.out.println("1. Cuci Kering (Kiloan)");
        System.out.println("2. Cuci Setrika (Kiloan)");
        System.out.println("3. Dry Cleaning (Satuan)");
        System.out.print("Pilih Layanan: ");
        int pilihan = in.nextInt();

        switch(pilihan) {
            case 1: layananAktif = new CuciKering(); break;
            case 2: layananAktif = new CuciSetrika(); break;
            case 3: layananAktif = new DryCleaning(); break;
            default: 
                System.out.println("Pilihan tidak tersedia!");
                return;
        }

        System.out.print("Masukkan Jumlah (Berat/Item): ");
        double inputVal = in.nextDouble();

        // Eksekusi Struk
        layananAktif.cetakStruk(inputVal);
        
        in.close();
    }
}