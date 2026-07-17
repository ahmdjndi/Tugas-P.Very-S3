package Soal_8;

public class Items {
    protected String nama;
    protected double damage;
    protected double critical;

    protected double totalDamage(){
        double td;
        td = damage * critical;
    return td;
    }
}
