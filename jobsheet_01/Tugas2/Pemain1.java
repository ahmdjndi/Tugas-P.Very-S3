public class Pemain1 {
    public String nama;
    public double kecepatan;
    public int kesehatan;
    public int vitalitas;
    
    public void berlari(){
        System.out.println("nama: " +nama+ " Sedang Berlari");
        System.out.println("kecepatan: " +kecepatan);
        System.out.println("vitalitas: " +vitalitas);
    }
    public boolean mati(){
        if (kecepatan <= 0) {
            return true;
        } else {
            return false;
        }
    }
}