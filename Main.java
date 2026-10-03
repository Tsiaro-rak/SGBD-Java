public class Main {
    public static void main(String[] args) {

        Object[] v1 = { 1, 2, 3 };
        Object[] v2 = { "Rakoto" };

        Domaine[] d1 = new Domaine[2];
        d1[0] = new Domaine("Integer", v1);
        d1[1] = new Domaine("Varchar", 1);

        Domaine[] d2 = new Domaine[1];
        d2[0] = new Domaine("Varchar", v2);

        Attribut a1 = new Attribut("Nom", d2);
        Attribut a2 = new Attribut("Age", d1);
        Attribut a3 = new Attribut("Genre", d1);

        Relation r1 = new Relation("Peronne");
        r1.add_attribut(a1);
        r1.add_attribut(a2);
        r1.add_attribut(a3);

        Individu i1 = new Individu();
        i1.add_value("Rakoto");
        i1.add_value(3);
        i1.add_value("M");

        Individu i2 = new Individu();
        i2.add_value("Rakoto");
        i2.add_value(3);
        i2.add_value("M");

        r1.add_individu(i1);
        r1.add_individu(i2);
        System.out.println(r1.count_individu() + " " + r1.individus.length);
        r1.afficher();

        Attribut[] att = new Attribut[2];
        att[0] = a1;
        att[1] = a2;

        Relation project = new Relation("Prjection de R1");
        project = r1.projection(att);
        project.afficher();
    }
}