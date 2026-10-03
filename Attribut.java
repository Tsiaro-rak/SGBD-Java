public class Attribut {
    String nom;
    Domaine[] domaine;

    public Attribut(String nom, Domaine[] domaine) {
        setNom(nom);
        setDomaine(domaine);
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDomaine(Domaine[] domaine) {
        this.domaine = domaine;
    }

    public String getNom() {
        return this.nom;
    }

    public Domaine[] getDomaine() {
        return this.domaine;
    }
}
