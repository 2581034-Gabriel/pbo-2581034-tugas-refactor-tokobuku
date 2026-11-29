package solid;

public class Transfer implements MetodeBayar {

    @Override
    public String getNamaMetode() {
        return "Transfer (+Rp2.500)";
    }

    @Override
    public int hitungTotal(int totalBelanja) {
        return totalBelanja + 2500;
    }
}