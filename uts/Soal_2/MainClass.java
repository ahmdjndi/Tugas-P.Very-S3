package Soal_2;

public class MainClass {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();
        Presensi ps1 = new Presensi();

        mhs1.setNim("121321");
        mhs1.setNama("Ahmad");
        mhs1.setKelas("10");
        ps1.setJumlah(10);

        System.out.println(ps1.absensi(mhs1));
    }
}
