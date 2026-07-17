public class Npc {
    public String idNpc;
    public String namaNpc;
    public double basicDamage;
    public Skill skill;
    public int levelNpc;
    public Senjata senjata;

    public double totalDamage(Skill sk, Senjata sj) {
        this.skill = sk;
        this.senjata = sj;
        double td;
        td = (basicDamage * levelNpc) + sk.dpsSkill + sj.damageOutput();
        return td;
    }

    public String castingSkill(Skill sk, Senjata sj) {
        String cs;
        this.skill = sk;
        this.senjata = sj;
        if (sk.boundarySkill < this.levelNpc) {
            cs ="Skill berhasil di casting\n"+
                "Damage output: " +totalDamage(sk,sj);
        } else {
            cs ="Skill gagal di casting\n" +
                "Level player terlalu rendah";
        }
        return cs;
    }

    public String profilNpc() {
        String profilNpc =  "Nama          : " + namaNpc + "\n" +
                            "Level         : " + levelNpc + "\n" +
                            skill.skillBio()+ "\n"+
                            senjata.detail()+ "\n";
        return profilNpc;
    }
    
 }
