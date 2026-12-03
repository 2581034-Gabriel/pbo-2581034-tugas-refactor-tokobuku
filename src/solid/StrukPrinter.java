public class StrukPrinter {

    public void cetak(String pelanggan, Keranjang keranjang, MetodeBayar metode,
                      int total, int bayar) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        for (Buku b : keranjang.getIsi()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + FormatRupiah.format(b.getHarga()));
            System.out.println("  Keterangan  : " + b.keterangan());
            System.out.println("  Harga akhir : " + FormatRupiah.format(b.hargaAkhir()));
        }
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
    }
}