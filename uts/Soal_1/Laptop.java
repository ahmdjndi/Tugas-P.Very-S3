public class Laptop {
    private String merk;
    private Memory ram;
    private Processor cpu;

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String detail(Processor cp, Memory rm){
        this.ram = rm;
        this.cpu = cp;
        String dt;
        dt = "Merk :" + getMerk()+"\n"+
             "Tipe M :" + cp.getTipe()+"\n"+
             "Clock : " + cp.getClock()+"\n"+
             "Jenis M : " + rm.getJenis()+"\n"+
             "Kapasitas : " + rm.getKapasitas();
        return dt;
    }

    public Laptop(Processor cp){
        this.cpu = cp;
  }
}
