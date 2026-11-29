package solid;

public class Tunai implements MetodeBayar {

    @Override
    public String getNamaMetode() {
        return "Tunai";
    }

    @Override
    public int hitungTotal(int totalBelanja) {
        return totalBelanja;
    }
}