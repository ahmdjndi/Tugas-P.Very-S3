public class MiniGame2 {
    public static void main(String[] args) {
        Senjata2 weapon = new Senjata2();
        weapon.tipe = "Long Sword";
        weapon.namaSenjata = "Grade Standar "+ weapon.tipe;
        weapon.basicDamage = 11.2;
        weapon.effek = 2;
        weapon.dayaHancur();

        Pemain2 newbie = new Pemain2();

        newbie.nama = "Xtreme Lighning Super Xstra";
        newbie.basicPower = 11;

        System.out.println("=========================================");
        System.out.println("Nama Pemain  : "+newbie.nama);
        System.out.println("Nama Senjata : "+weapon.namaSenjata);
        System.out.println("Daya Hancur  : "+newbie.totalPower(weapon));
        System.out.println("=========================================");
       
    }
}
