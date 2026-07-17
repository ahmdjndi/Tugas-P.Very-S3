package Soal_6;

public class MartialArt extends Fighter {
    private double doubleHit;
    
    public double getDoubleHit() {
        return doubleHit;
    }

    public void setDoubleHit(double doubleHit) {
        this.doubleHit = doubleHit;
    }

    public double totalDamage(){
        double td;
        td = (basicDamage * getDoubleHit()) + powerPunch;
    return td;
    }
}
