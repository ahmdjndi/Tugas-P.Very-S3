public class Pemain2 {
    public String nama;
    public int basicPower;
    private Senjata2 sjt;

    public double totalPower(Senjata2 s) {
        sjt = s;
        double tp;
        tp = basicPower + sjt.dayaHancur();
        return tp;
    }
}
