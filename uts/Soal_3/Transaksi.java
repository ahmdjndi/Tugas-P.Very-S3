package Soal_3;

public class Transaksi {
    private int no;
    private Pembeli pembeli;
    private Barang barang;

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public String dataTransaksi(Pembeli pbl, Barang brg){
        this.pembeli = pbl;
        this.barang =brg;
        String dt;
        dt = "no : " + getNo()+"\n"+
              "Nama P : " + pbl.getNamaPembeli()+"\n"+
              "Nama B : " + brg.getNamaBarang();
        return dt;
    }
}
