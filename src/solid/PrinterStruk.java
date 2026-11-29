package solid;

public interface PrinterStruk {

    void cetak(
            String pelanggan,
            Keranjang keranjang,
            MetodeBayar metodeBayar,
            int totalBelanja,
            int totalBayar
    );
}