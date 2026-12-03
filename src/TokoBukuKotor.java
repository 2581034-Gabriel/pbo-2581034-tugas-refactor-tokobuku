// =====================================================================
// TokoBukuKotor.java — program ini BERJALAN BENAR, tapi desainnya buruk.
// Tugas Anda: refactor sampai memenuhi SOLID, dengan keluaran yang
// SAMA PERSIS seperti sebelum di-refactor.
// =====================================================================

class Toko {
    Keranjang keranjang = new Keranjang();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();

    void tambah(Buku buku) {
        keranjang.tambah(buku);
    }

    void checkout(String pelanggan, String alamatEmail, MetodeBayar metode) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getIsi()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + FormatRupiah.format(b.getHarga()));
            System.out.println("  Keterangan  : " + b.keterangan());
            System.out.println("  Harga akhir : " + FormatRupiah.format(b.hargaAkhir()));
        }
        int total = keranjang.hitungTotalBelanja();
        int bayar = metode.hitungTotalBayar(total);
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + FormatRupiah.format(total));
        System.out.println("Metode bayar  : " + metode.getNama());
        System.out.println("Total bayar   : " + FormatRupiah.format(bayar));
        System.out.println("Berat kiriman : " + keranjang.hitungTotalBerat() + " gram");

        System.out.println("-------------- LINK UNDUH ---------------");
        for (DapatDiunduh d : keranjang.getDapatDiunduh()) {
            System.out.println(d.linkUnduh());
        }
        System.out.println("-----------------------------------------");

        riwayat.simpan(pelanggan + ";" + keranjang.jumlahBuku() + " buku;" + FormatRupiah.format(bayar));
        email.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + FormatRupiah.format(bayar));
    }
}

public class TokoBukuKotor {
    public static void main(String[] args) {
        Toko toko = new Toko();
        toko.tambah(new BukuCetak("Pemrograman Java", "John Doe", 120000, 750));
        toko.tambah(new BukuCetak("Algoritma Dasar", "Jane Smith", 95000, 400));
        toko.tambah(new BukuDigital("Belajar OOP", "Ani Wijaya", 80000, 12.5));
        toko.tambah(new BukuAudio("Kisah Programmer", "Budi Santoso", 60000, 240));
        toko.checkout("Sari", "sari@mail.com", new EWallet());
    }
}