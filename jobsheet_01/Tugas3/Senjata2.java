public class Senjata2 {
    public String tipe;
    public String namaSenjata;
    public double basicDamage;
    public int effek;

    public double dayaHancur() {
        double dy;
        dy = basicDamage * effek;
        return dy;
    }
}
