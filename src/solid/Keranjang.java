
package solid;

import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private final List<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public List<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public int hitungTotal() {
        int total = 0;

        for (Buku buku : daftarBuku) {
            total += buku.getHargaAkhir();
        }

        return total;
    }

    public boolean isKosong() {
        return daftarBuku.isEmpty();
    }
}
