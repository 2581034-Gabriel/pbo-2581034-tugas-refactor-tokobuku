package solid;

public class EmailSender implements PengirimNotifikasi {

    @Override
    public void kirim(String alamat, String pesan) {
        System.out.println("[EMAIL " + alamat + "] " + pesan);
    }
}