import java.util.ArrayList;
import java.util.List;

public class Relation {
    String nom;
    List<Attribut> attributs = new ArrayList<>();
    List<Individu> individus = new ArrayList<>();

    public Relation(String nom, List<Attribut> attributs, List<Individu> individus) {
        this.nom = nom;
        this.attributs = attributs;
        this.individus = individus;
    }
    

    public Relation(Relation r) {
        setIndividus(r.getIndividus());
        setAttributs(r.getAttributs());
    }

    public Relation(String n) {
        nom = n;
    }

    public Relation() {

    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAttributs(List<Attribut> attributs) {
        this.attributs = attributs;
    }

    public String getNom() {
        return nom;
    }

    public List<Attribut> getAttributs() {
        return attributs;
    }

    public List<Individu> getIndividus() {
        return individus;
    }

    public void setIndividus(List<Individu> Listindividus) {
        for (int i = 0; i < Listindividus.size(); i++) {
            if (estCompatible(Listindividus.get(i))) {
                this.individus.add(Listindividus.get(i));
            }
        }
    }

    public void addIndividu(Individu i) {
        if (estCompatible(i)) {
            individus.add(i);
        }
    }

    public void afficher() {
        System.out.println("| RELATION :" + nom + " |\n");
        System.out.println("NB colonnes: " + attributs.size());
        System.out.println("NB lignes: " + individus.size());
        System.out.println("");
        for (int i = 0; i < attributs.size(); i++) {
            if (attributs.get(i) != null) {
                System.out.print("---" + attributs.get(i).getNom() + "---");
            }
        }
        System.out.println(" ");
        for (int j = 0; j < individus.size(); j++) {
            if (individus.get(j) != null) {
                for (int i = 0; i < individus.get(j).getValues().size(); i++) {
                    if (individus.get(j).getValues().get(i) != null) {
                        System.out.print("---" + individus.get(j).getValues().get(i) + "---");
                    }
                }
            }
            System.out.println("");
        }
        System.out.println("");
    }

    public boolean estCompatible(Individu individu) {
        if (individu.getValues().size() != attributs.size()) {
            System.out.println("Tailles différentes avec les valeurs : ");
            for (int i = 0; i < individu.getValues().size(); i++) {
                System.out.println(individu.getValues().get(i));
            }
            System.out.println("incompatible avec la relation :" + getNom());
            return false;
        }
        int ok = 0;
        for (int i = 0; i < attributs.size(); i++) {
            boolean dejaValide = false;
            for (int j = 0; j < attributs.get(i).getDomaine().length; j++) {
                if (attributs.get(i).getDomaine()[j].getEstValeur()) {
                    for (int k = 0; k < attributs.get(i).getDomaine()[j].getValeurs().size(); k++) {
                        if (attributs.get(i).getDomaine()[j].getValeurs().get(k) == individu.getValues().get(i)) {
                            if (dejaValide) {
                                continue;
                            }
                            ok++;
                            dejaValide = true;
                        }
                    }
                } else {
                    if (individu.getValues().get(i).getClass().getSimpleName().equals("String")
                            && attributs.get(i).getDomaine()[j].getType().equals("Varchar")) {
                        String tmp = (String) individu.getValues().get(i);
                        if (tmp.length() <= attributs.get(i).getDomaine()[j].getTaille()) {
                            if (dejaValide) {
                                continue;
                            }
                            ok++;
                            dejaValide = true;
                        } else {
                            System.out.println(
                                    "Varchar out of bounds, tokony : "
                                            + attributs.get(i).getDomaine()[j].getTaille()
                                            + " lasa " + tmp.length());
                        }
                    }
                    if (individu.getValues().get(i).getClass().getSimpleName()
                            .equals(attributs.get(i).getDomaine()[j].getType())) {
                        if (dejaValide) {
                            continue;
                        }
                        ok++;
                        dejaValide = true;
                    }
                }
            }
        }
        if (ok == attributs.size()) {
            return true;
        }
        return false;
    }

    public boolean attributValide(Attribut a) {
        for (int i = 0; i < attributs.size(); i++) {
            if (attributs.get(i).getNom().equalsIgnoreCase(a.getNom())) {
                return true;
            }
        }
        return false;
    }

    public List<Attribut> projeterAttribut(List<Attribut> a) {
        List<Attribut> res = new ArrayList<>();
        for (int i = 0; i < a.size(); i++) {
            if (attributValide(a.get(i))) {
                res.add(a.get(i));
            }
        }
        return res;
    }

    public List<Object> getIndividuVal(List<Attribut> a, Individu individu) {
        List<Object> res = new ArrayList<>();
        for (int i = 0; i < a.size(); i++) {
            for (int j = 0; j < attributs.size(); j++) {
                if (attributs.get(j).getNom().equalsIgnoreCase(a.get(i).getNom())) {
                    res.add(individu.getValues().get(j));
                }
            }
        }
        return res;
    }

    public List<Individu> projeterIndividu(List<Attribut> a) {
        List<Individu> res = new ArrayList<>();
        for (int i = 0; i < individus.size(); i++) {
            res.add(new Individu(getIndividuVal(a, individus.get(i))));
        }
        return res;
    }

    public Relation projeter(List<Attribut> a, String nom) {
        Relation res = new Relation(nom);
        res.setAttributs(projeterAttribut(a));
        res.setIndividus(projeterIndividu(a));
        res.removeDoublon();
        return res;
    }

    public List<Integer> getIdAttribut(List<Attribut> a) {
        List<Integer> res = new ArrayList<>();
        for (int j = 0; j < a.size(); j++) {
            for (int i = 0; i < attributs.size(); i++) {
                if (attributs.get(i).getNom().equalsIgnoreCase(a.get(j).getNom())) {
                    res.add(i);
                }
            }
        }
        return res;
    }

    public List<Individu> selectIndividu(List<Integer> ids, List<Object> o, List<String> operateur) {
        List<Individu> selected = new ArrayList<>();
        for (int i = 0; i < individus.size(); i++) {
            int ok = 0;
            for (int j = 0; j < ids.size(); j++) {
                if (operateur.get(j).equals("=")) {
                    if (individus.get(i).getValues().get(ids.get(j)) == o.get(j)) {
                        ok++;
                    }
                } else if (operateur.get(j).equals(">") && o.get(j).getClass().isInstance(2)) {
                    if ((int) individus.get(i).getValues().get(ids.get(j)) > (int) o.get(j)) {
                        ok++;
                    }
                } else if (operateur.get(j).equals("<") && o.get(j).getClass().isInstance(2)) {
                    if ((int) individus.get(i).getValues().get(ids.get(j)) < (int) o.get(j)) {
                        ok++;
                    }
                }
            }
            if (ok == ids.size()) {
                selected.add(individus.get(i));
            }
        }
        return selected;
    }

    public Relation selectionner(List<Attribut> attributs, List<Object> val, List<String> operateur, String nom) {
        Relation res = new Relation(nom);
        res.setAttributs(this.attributs);
        List<Integer> idAtt = getIdAttribut(attributs);
        List<Individu> individuValide = selectIndividu(idAtt, val, operateur);
        res.setIndividus(individuValide);
        return res;
    }

    public boolean memeAtttributs(Relation r) {
        if (this.attributs.size() != r.getAttributs().size()) {
            return false;
        }
        int ok = 0;
        for (int i = 0; i < this.attributs.size(); i++) {
            for (int j = 0; j < r.getAttributs().size(); j++) {
                if (this.attributs.get(i) == r.getAttributs().get(j)) {
                    ok++;
                }
            }
        }
        if (ok == this.attributs.size()) {
            return true;
        }
        return false;
    }

    public void removeDoublon() {
        for (int i = 0; i < this.individus.size() - 1; i++) {
            for (int j = i + 1; j < this.individus.size(); j++) {
                int idem = 0;
                for (int k = 0; k < attributs.size(); k++) {
                    if (individus.get(i).getValues().get(k).equals(individus.get(j).getValues().get(k))) {
                        idem++;
                    }
                }
                if (idem == attributs.size()) {
                    this.individus.remove(j);
                    j--;
                }
            }
        }
    }

    public Relation union(Relation r, String nom) {
        if (!memeAtttributs(r)) {
            System.out.println("attributs differents");
            return null;
        }
        Relation res = new Relation(nom);
        res.setAttributs(this.attributs);
        res.setIndividus(this.individus);
        res.setIndividus(r.getIndividus());
        res.removeDoublon();
        return res;
    }

    public List<Object> extraire(Individu ind, List<Integer> ids) {
        List<Object> res = new ArrayList<>();
        for (int id : ids) {
            res.add(ind.getValues().get(id));
        }
        return res;
    }

    public boolean existe(Individu cle, Individu ligneS, List<Integer> idA, List<Integer> idB) {
        for (Individu ind : individus) {
            if (extraire(ind, idA).equals(cle.getValues())
                    && extraire(ind, idB).equals(ligneS.getValues())) {
                return true;
            }
        }
        return false;
    }

    public Relation division(Relation s, String nom) {
        List<Attribut> a = new ArrayList<>();
        for (Attribut att : attributs) {
            if (!s.attributValide(att)) {
                a.add(att);
            }
        }
        List<Integer> idA = getIdAttribut(a);
        List<Integer> idB = getIdAttribut(s.getAttributs());

        Relation tmp = projeter(a, "Rtmp");
        tmp.afficher();
        Relation res = new Relation(nom);
        res.setAttributs(a);

        for (Individu c : tmp.getIndividus()) {
            boolean tous = true;
            for (Individu ligneS : s.getIndividus()) {
                if (!existe(c, ligneS, idA, idB)) {
                    tous = false;
                }
            }
            if (tous) {
                res.addIndividu(c);
            }
        }
        return res;
    }
}