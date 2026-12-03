import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Keranjang {
    private final List<Buku> isi = new ArrayList<>();
    private final List<DapatDikirim> dapatDikirim = new ArrayList<>();
    private final List<DapatDiunduh> dapatDiunduh = new ArrayList<>();

    public void tambah(Buku buku) {
        isi.add(buku);
        buku.daftarkanKe(this);
    }

    public void tambahDapatDikirim(DapatDikirim item) {
        dapatDikirim.add(item);
    }

    public void tambahDapatDiunduh(DapatDiunduh item) {
        dapatDiunduh.add(item);
    }

    public List<Buku> getIsi() {
        return Collections.unmodifiableList(isi);
    }

    public List<DapatDiunduh> getDapatDiunduh() {
        return Collections.unmodifiableList(dapatDiunduh);
    }

    public int jumlahBuku() {
        return isi.size();
    }

    public int hitungTotalBelanja() {
        int total = 0;
        for (Buku b : isi) {
            total += b.hargaAkhir();
        }
        return total;
    }

    public int hitungTotalBerat() {
        int total = 0;
        for (DapatDikirim d : dapatDikirim) {
            total += d.getBeratGram();
        }
        return total;
    }
}