package Soal_4;

public class MainClass {
    public static void main(String[] args) {
        Lingkaran lingkaran = new Lingkaran();
        PersegiPanjang pp = new PersegiPanjang();

        lingkaran.setR(7);
        pp.setPanjang(10);
        pp.setLebar(5);
        
        System.out.println("Lingkarang: ");
        System.out.println("Luas: " + lingkaran.luas());
        System.out.println("Keliling: " + lingkaran.keliling());
        System.out.println("\nPersegi Panjang: ");
        System.out.println("Luas: " + pp.luas());
        System.out.println("Keliling: " + pp.keliling());
    
    }
}