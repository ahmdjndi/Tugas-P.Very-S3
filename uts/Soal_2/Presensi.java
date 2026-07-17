package Soal_2;

public class Presensi {
    private int jumlah;

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public String absensi(Mahasiswa mhs){
        String abs;
        abs = mhs.biodata()+"\n"+
              "Jumlah : " +getJumlah();
        return abs;
    }
}
