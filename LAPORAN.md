# Laporan Refactor Toko Buku

## S - Single Responsibility Principle

**(a) Kode awal yang melanggar**
```java
class Toko {
    ...
    void checkout(String pelanggan, String alamatEmail, String metode) {
        System.out.println("================ STRUK =================");
        ...
        riwayat.simpan(...);
        email.kirim(...);
    }
    String formatRupiah(int angka) { ... }
}
```

**(b) Masalah**
Class `Toko` mengerjakan banyak hal sekaligus: menyimpan keranjang, menghitung harga, mencetak struk,
memformat rupiah, menyimpan riwayat, dan mengirim email. Kalau format struk berubah, aturan harga berubah,
atau cara kirim notifikasi berubah, semuanya harus mengubah class yang sama.

**(c) Hasil refactor**
`Keranjang` (menyimpan isi dan menghitung total), `StrukPrinter` (mencetak struk), `FormatRupiah`
(format angka), `FileRiwayat` (riwayat), `EmailSender` (notifikasi), `CheckoutService` (mengatur alur).

## O - Open/Closed Principle

**(a) Kode awal yang melanggar**
```java
int totalBayar(String metode, int totalBelanja) {
    if (metode.equals("TUNAI")) {
        return totalBelanja;
    } else if (metode.equals("TRANSFER")) {
        return totalBelanja + 2500;
    } else if (metode.equals("EWALLET")) {
        return totalBelanja * 98 / 100;
    }
    return totalBelanja;
}
```

**(b) Masalah**
Setiap menambah metode bayar baru, saya harus membuka dan mengubah method ini (dan `namaMetode`).
Begitu juga `switch (b.jenis)` di `hargaAkhir` dan `keterangan` untuk jenis buku baru. Kode lama jadi
rawan rusak setiap ada fitur baru.

**(c) Hasil refactor**
`MetodeBayar` dengan `Tunai`, `Transfer`, `EWallet`. Untuk buku: `Buku` dengan `hargaAkhir()` dan
`keterangan()` yang diimplementasikan `BukuCetak`, `BukuDigital`, `BukuAudio`. Menambah jenis baru
cukup menambah class baru.

## L - Liskov Substitution Principle

**(a) Kode awal yang melanggar**
```java
public int getBeratGram() {
    if (!jenis.equals("CETAK")) {
        throw new UnsupportedOperationException(judul + " tidak punya berat");
    }
    return beratGram;
}
```

**(b) Masalah**
`Buku` bisa dipakai sebagai `Produk`, tetapi buku digital dan audio melempar exception ketika
`getBeratGram()` dipanggil. Kode yang memegang `Produk` tidak bisa percaya bahwa semua method aman
dipanggil, jadi subtipe tidak bisa menggantikan tipe induknya.

**(c) Hasil refactor**
`Buku` (abstract) hanya berisi hal yang berlaku untuk semua buku. `BukuCetak`, `BukuDigital`, dan
`BukuAudio` tidak lagi memiliki method yang tidak bisa mereka penuhi, tanpa
`UnsupportedOperationException`.

## I - Interface Segregation Principle

**(a) Kode awal yang melanggar**
```java
interface Produk {
    String getJudul();
    String getPenulis();
    int getHarga();
    int getBeratGram();      // hanya masuk akal untuk buku cetak
    String linkUnduh();      // hanya masuk akal untuk buku digital & audio
    int getDurasiMenit();    // hanya masuk akal untuk buku audio
}
```

**(b) Masalah**
Interface `Produk` terlalu gemuk. Class yang mengimplementasikannya dipaksa punya method yang tidak
relevan, sehingga harus diisi dengan exception.

**(c) Hasil refactor**
`DapatDikirim` (hanya `getBeratGram()`) dipakai `BukuCetak`, dan `DapatDiunduh` (hanya `linkUnduh()`)
dipakai `BukuDigital` dan `BukuAudio`. `Keranjang` menyimpan daftar per kemampuan ini.

## D - Dependency Inversion Principle

**(a) Kode awal yang melanggar**
```java
class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
    ...
}
```

**(b) Masalah**
`Toko` membuat sendiri `EmailSender` dan `FileRiwayat` dengan `new`, sehingga terikat langsung ke
implementasi konkret. Mengganti email dengan SMS, atau file dengan database, berarti mengubah `Toko`.
Class ini juga sulit diuji.

**(c) Hasil refactor**
`CheckoutService` menerima `StrukPrinter`, `PenyimpanRiwayat`, dan `PengirimNotifikasi` lewat
constructor, dengan dua yang terakhir bertipe interface. Implementasinya (`FileRiwayat`, `EmailSender`)
dibuat di `main` pada `TokoBukuSolid`.

## Bagian yang tidak perlu diberi abstraksi (YAGNI/KISS)

Saya tidak membuat interface untuk `StrukPrinter` dan `FormatRupiah`. Hanya ada satu cara mencetak
struk dan satu format rupiah, dan belum ada kebutuhan menggantinya. Membuat interface sekarang hanya
menambah file tanpa manfaat nyata. Kalau nanti butuh struk versi PDF, interface baru bisa dibuat saat itu.