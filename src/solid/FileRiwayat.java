package solid;

public class FileRiwayat implements PenyimpanRiwayat {

    @Override
    public void simpan(String data) {
        System.out.println("[FILE riwayat.txt] " + data);
    }
}