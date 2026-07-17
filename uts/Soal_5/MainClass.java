package Soal_5;

public class MainClass {
    public static void main(String[] args) {
        Sword sword = new Sword();
        sword.setRadiance(2.5);
        System.out.println("Damage Pedang: " + sword.totalDamage());

        Spear spear = new Spear();
        spear.setAura(15);
        System.out.println("Damage Tombak: " + spear.spearHit());

    }
}