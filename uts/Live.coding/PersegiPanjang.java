import Soal_4.BangunDatar;

public class PersegiPanjang implements BangunDatar {
    private double panjang;
    private double lebar;

    public double getPanjang() {
        return panjang;
    }

    public void setPanjang(double panjang) {
        this.panjang = panjang;
    }

    public double getLebar() {
        return lebar;
    }

    public void setLebar(double lebar) {
        this.lebar = lebar;
    }


    @Override
    public double luas() {
       double ls;
       ls = getPanjang() * getLebar();
    return ls;
    }

    @Override
    public double keliling() {
        double kl;
        kl = 2 * (getPanjang() + getLebar());
    return kl;
    }
    
}
