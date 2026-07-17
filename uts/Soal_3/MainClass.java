package Soal_3;

public class MainClass {
    public static void main(String[] args) {
        Transaksi trs = new Transaksi();
        Pembeli pb = new Pembeli();
        Barang br = new Barang();

        trs.setNo(10);
        pb.setNamaPembeli("Jun");
        br.setNamaBarang("Kardus");

        System.out.println(trs.dataTransaksi(pb, br));
    }
}
