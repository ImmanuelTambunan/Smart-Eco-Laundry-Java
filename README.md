# 🧺 Smart Eco-Laundry System (Java OOP Edition)

## 📖 1. Studi Kasus: "Digitalisasi Laundry Pak Budi"
Pak Budi memiliki usaha laundry bernama **"Eco-Laundry"** di dekat kampus IT Del. Seiring bertambahnya pelanggan, Pak Budi mulai kewalahan karena jenis layanan di tokonya semakin beragam dengan aturan hitung yang berbeda-beda:

1.  **Layanan Kiloan (Cuci Kering & Cuci Setrika)**: Dihitung berdasarkan berat (Kg).
2.  **Layanan Satuan (Dry Cleaning)**: Dihitung per helai (Item) karena membutuhkan penanganan khusus.

Pak Budi membutuhkan sistem digital yang **terstruktur** untuk memastikan setiap layanan dihitung dengan benar sesuai kategorinya menggunakan konsep OOP.

---

## 🏗️ 2. Solusi Pemodelan (Model-Driven Development)

### **A. Abstraction (Abstract Class: `Layanan.java`)**
Model induk yang mewajibkan setiap sub-class memiliki:
* **Atribut**: `nama` & `hargaDasar`.
* **Method `hitungBiaya()`**: Fungsi abstrak yang wajib diimplementasikan anak kelas.

### **B. Inheritance (Pewarisan)**
* `CuciKering` & `CuciSetrika`: Menggunakan rumus `Berat * Harga`.
* `DryCleaning`: Memiliki logika tambahan biaya chemical **Rp 5.000**.

---

## 📥 3. Contoh Skenario Output

**Skenario 1: Cuci Setrika (3.5 Kg)**
```text
------------------------------------------
         STRUK SMART ECO-LAUNDRY         
------------------------------------------
Layanan      : Cuci Setrika (Kiloan)
Harga/Satuan : Rp 7000
Jumlah/Berat : 3.5
Total Biaya  : Rp 24500
------------------------------------------

**Skenario 2: Layanan Satuan (Dry Cleaning)**

``` text
Gunakan ini untuk ngetes apakah logika Inheritance khusus (biaya tambahan chemical) sudah jalan.

Pilih Menu: 3 (Dry Cleaning)

Input Jumlah/Berat: 2 (Dihitung per item/helai)

Expected Output:
(Rumus: (2 item x 25.000) + 5.000 biaya chemical)
------------------------------------------
         STRUK SMART ECO-LAUNDRY         
------------------------------------------
Layanan      : Dry Cleaning (Satuan)
Harga/Satuan : Rp 25000
Jumlah/Berat : 2.0
Total Biaya  : Rp 55000
------------------------------------------