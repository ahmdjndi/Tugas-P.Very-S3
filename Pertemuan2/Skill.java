public class Skill {
    public String idSkill;
    public String namaSkill;
    public String kategoriSkill;
    public String jenisSkill;
    public int boundarySkill;
    public double dpsSkill;

    public String skillBio() {
        return "Skill         : " + namaSkill + "\n" +
                "Kategori      : " + kategoriSkill + "\n" +
                "Jenis         : " + jenisSkill;
    }
    

}
