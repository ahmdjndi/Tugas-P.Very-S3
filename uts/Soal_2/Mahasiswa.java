package Soal_2;

public class Mahasiswa {
    private String nim;
    private String nama;
    private String kelas;

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKelas() {
        return kelas;
    }

    public void setKelas(String kelas) {
        this.kelas = kelas;
    }

    public String biodata(){
        String bio;
        bio = "Nim : " + getNim()+"\n"+
              "Nama : " + getNama()+"\n"+
              "Kelas : " + getKelas();
        return bio;
    }
}
