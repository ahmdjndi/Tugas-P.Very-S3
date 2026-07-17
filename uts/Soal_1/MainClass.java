public class MainClass {
    public static void main(String[] args) {
        Processor psc = new Processor();
        Memory mr = new Memory();
        Laptop lt = new Laptop(psc);

        psc.setTipe("Intel Core i7");
        psc.setClock(3.5);
        mr.setJenis("DDR4");
        mr.setKapasitas("16GB");
        lt.setMerk("Asus ROG");
        lt.detail(psc, mr);

        System.out.println(lt.detail(psc, mr));

    }
}
