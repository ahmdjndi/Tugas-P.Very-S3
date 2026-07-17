package Soal_5;

public class Sword extends Weapon {
    private double radiance;

    public double getRadiance() {
        return radiance;
    }

    public void setRadiance(double radiance) {
        this.radiance = radiance;
    }

    public double totalDamage(){
        double td;
        td = basicAttack * getRadiance();
    return td;
    }
}
