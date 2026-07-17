import Soal_4.BangunDatar;

public class Lingkaran implements BangunDatar{
    private double r;
    private final double phi = 3.14;

    public double getR() {
        return r;
    }

    public void setR(double r) {
        this.r = r;
    }

    @Override
    public double luas(){
        double ls;
        ls = phi * (getR() * getR());
    return ls;
    }

    @Override
    public double keliling() {
        double kl;
        kl = 2 * (phi * getR());
    return kl;
    }
    
}
