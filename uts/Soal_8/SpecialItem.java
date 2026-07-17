package Soal_8;

public class SpecialItem extends Items implements Condition {

    private int curse;

    public int getCurse() {
      return curse;
    }

    public void setCurse(int curse) {
      this.curse = curse;
    }

    @Override
    public String bind() {
        String b;
        b = "Nama Items : " + nama;
    return b;
    }

    public double damagePower(){
        double dp;
        dp = totalDamage() * getCurse();
    return dp;
    }
    
}
