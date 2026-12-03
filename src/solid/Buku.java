public abstract class Buku {
    private final String judul;
    private final String penulis;
    private final int harga;

    protected Buku(String judul, String penulis, int harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getHarga() {
        return harga;
    }

    public abstract int hargaAkhir();

    public abstract String keterangan();

    // Hook: subclass mendaftarkan dirinya ke keranjang sesuai kemampuannya.
    public void daftarkanKe(Keranjang keranjang) {
    }

    protected String slug() {
        return judul.toLowerCase().replace(' ', '-');
    }
}