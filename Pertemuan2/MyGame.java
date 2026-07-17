public class MyGame {
    public static void main(String[] args) {
    Skill skl = new Skill();
    skl.idSkill = "01";
    skl.namaSkill = "Fireball";
    skl.kategoriSkill = "Basic";
    skl.jenisSkill = "Aktive";
    skl.boundarySkill = 5;
    skl.dpsSkill = 10;

    Item it = new Item();
    it.idItem = "01";
    it.namaItem = "Gems of Fire";
    it.bonusDamage = 4;

    Senjata weapon = new Senjata();
    weapon.idSenjata = "PD-01";
    weapon.namaSenjata ="Magic Sword";
    weapon.jenisSenjata = "LONG SWORD";
    weapon.basicDamage = 11.2;
    weapon.damage(it);
    weapon.damageOutput();

    Npc ai = new Npc();
    ai.idNpc = "NPC-01";
    ai.namaNpc = "Wizard";
    ai.basicDamage = 5;
    ai.levelNpc = 6;
    ai.totalDamage(skl,weapon);

    System.out.println(ai.profilNpc());
    System.out.println(ai.castingSkill(skl,weapon));
 }
}