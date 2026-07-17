public class Senjata {
    public String idSenjata;
    public String namaSenjata;
    public String jenisSenjata;
    public double basicDamage;
    public Item item;

    public double damage(Item itm) {
        this.item = itm;
        double dmg;
        dmg = basicDamage * itm.bonusDamage;
        return dmg;
    }

    public String detail() {
        String detail = "Senjata       : " + namaSenjata + "\n" +
                        "Jenis         : " + jenisSenjata + "\n" +
                        "Damage        : " + basicDamage;
        return detail;
    }
    

    public double damageOutput() {
        double dO;
        dO = this.damage(this.item);;
        return dO;
    }
}
