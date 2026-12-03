public class CheckoutService {
    private final StrukPrinter printer;
    private final PenyimpanRiwayat riwayat;
    private final PengirimNotifikasi notifikasi;

    public CheckoutService(StrukPrinter printer, PenyimpanRiwayat riwayat,
                           PengirimNotifikasi notifikasi) {
        this.printer = printer;
        this.riwayat = riwayat;
        this.notifikasi = notifikasi;
    }

    public void checkout(String pelanggan, String alamatEmail,
                         Keranjang keranjang, MetodeBayar metode) {
        int total = keranjang.hitungTotalBelanja();
        int bayar = metode.hitungTotalBayar(total);

        printer.cetak(pelanggan, keranjang, metode, total, bayar);

        riwayat.simpan(pelanggan + ";" + keranjang.jumlahBuku() + " buku;"
                + FormatRupiah.format(bayar));
        notifikasi.kirim(alamatEmail, "Terima kasih " + pelanggan
                + ", total bayar " + FormatRupiah.format(bayar));
    }
}