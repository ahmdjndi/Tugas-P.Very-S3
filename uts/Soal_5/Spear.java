package Soal_5;

public class Spear extends Weapon{
    private int aura;

    public int getAura() {
        return aura;
    }

    public void setAura(int aura) {
        this.aura = aura;
    }

    public double spearHit(){
        double sh;
        sh = basicAttack * getAura();
    return sh;
    }
    
}
