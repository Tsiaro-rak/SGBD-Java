public class Relation {
    String nom;
    Attribut[] attributs = new Attribut[1];
    Individu[] individus = new Individu[1];

    public Relation(String n) {
        nom = n;
    }

    public Relation(Attribut[] attributs, Individu[] individus) {
        this.attributs = attributs;
        this.individus = individus;
    }

    public int count_attribut() {
        int res = 0;
        for (int i = 0; i < attributs.length; i++) {
            if (attributs[i] != null) {
                res++;
            }
        }
        return res;
    }

    public Individu[] getIndividus() {
        return individus;
    }

    public void add_attribut(Attribut new_attribut) {
        for (int i = 0; i < attributs.length; i++) {
            if (attributs[i] == null) {
                attributs[i] = new_attribut;
                Attribut[] tmp = new Attribut[attributs.length + 1];
                for (int j = 0; j < attributs.length; j++) {
                    tmp[j] = attributs[j];
                }
                this.attributs = tmp;
                System.out.println("Attribut: '" + new_attribut.getNom() + "', ajouté à la relation : '" + nom + "'");
                return;
            }
        }
        System.out.println("Aucune place trouvée.");
    }

    public Attribut[] getAttributs() {
        return this.attributs;
    }

    public void afficher() {
        for (int i = 0; i < attributs.length; i++) {
            if (attributs[i] != null) {
                System.out.print("---" + attributs[i].getNom() + "---");
            }
        }
        System.out.println(" ");
        for (int j = 0; j < individus.length; j++) {
            if (individus[j] != null) {
                for (int i = 0; i < individus[j].getValues().length; i++) {
                    if (individus[j].getValues()[i] != null) {
                        System.out.print("---" + individus[j].getValues()[i] + "---");
                    }
                }
            }
            System.out.println("");
        }
        System.out.print("");
    }

    public boolean estCompatible(Individu individu) {
        if (individu.count_values() != count_attribut()) {
            System.out.println("Tailles différentes");
            return false;
        }
        int ok = 0;
        for (int i = 0; i < attributs.length; i++) {
            if (attributs[i] != null) {
                for (int j = 0; j < attributs[i].getDomaine().length; j++) {
                    if (attributs[i].getDomaine()[j] != null) {
                        if (attributs[i].getDomaine()[j].getEstValeur()) {
                            for (int k = 0; k < attributs[i].getDomaine()[j].getValeurs().length; k++) {
                                if (attributs[i].getDomaine()[j].getValeurs()[k] == individu.getValues()[i]) {
                                    ok++;
                                }
                            }
                        } else {
                            if (individu.getValues()[i].getClass().getSimpleName().equals("String")
                                    && attributs[i].getDomaine()[j].getType().equals("Varchar")) {
                                String tmp = (String) individu.getValues()[i];
                                if (tmp.length() <= attributs[i].getDomaine()[j].getTaille()) {
                                    ok++;
                                } else {
                                    System.out.println(
                                            "Varchar out of bounds, tokony : "
                                                    + attributs[i].getDomaine()[j].getTaille()
                                                    + " lasa " + tmp.length());
                                }
                            }
                            if (individu.getValues()[i].getClass().getSimpleName()
                                    .equals(attributs[i].getDomaine()[j].getType())) {
                                ok++;
                            }
                        }
                    }
                }
            }
        }
        if (ok == count_attribut()) {
            return true;
        }
        return false;
    }

    public void add_individu(Individu individu) {
        if (estCompatible(individu)) {
            for (int i = 0; i < individus.length; i++) {
                if (individus[i] == null) {
                    individus[i] = individu;
                    Individu[] tmp = new Individu[individus.length + 1];
                    for (int j = 0; j < individus.length; j++) {
                        tmp[j] = individus[j];
                    }
                    individus = tmp;
                    System.out.println("Individu ajouté avec succès.");
                    return;
                }
            }
        }
        System.out.println("Individu non compatible ou probleme dans le code.");
    }

    public int count_individu() {
        int res = 0;
        for (int i = 0; i < individus.length; i++) {
            if (individus[i] != null) {
                res++;
            }
        }
        return res;
    }

    public void empiler() {
        if (individus.length > count_individu()) {
            int taille = count_individu() + 1;
            int j = 0;
            Individu[] res = new Individu[taille];
            for (int i = 0; i < individus.length; i++) {
                if (individus[i] != null) {
                    res[j] = individus[i];
                    j++;
                }
            }
            individus = res;
            System.out.println("Empilement réussi\n");
        }
    }

    public void delete_doublon() {
        for (int i = 0; i < individus.length - 1; i++) {
            int idem = 0;
            for (int j = i + 1; j < individus.length - i - 1; j++) {
                for (int k = 0; k < attributs.length; k++) {
                    Object o1 = individus[i].getValues()[k];
                    Object o2 = individus[j].getValues()[k];
                    if (o1 == o2) {
                        idem++;
                    }
                }
            }
            if (idem == attributs.length) {
                individus[i] = null;
                System.out.println("1 individu supprimé");
            }
        }
        empiler();
    }

    public int getId(String nom) {
        for (int i = 0; i < attributs.length; i++) {
            if (nom.equalsIgnoreCase(attributs[i].getNom())) {
                return i;
            }
        }
        return -1;
    }

    public Relation projection(Attribut[] arg) {
        int[] id = new int[arg.length];
        for (int i = 0; i < arg.length; i++) {
            if (arg[i] != null) {
                id[i] = getId(arg[i].getNom());
            }
        }
        Individu[] new_individu = new Individu[individus.length];
        for (int i = 0; i < individus.length; i++) {
            new_individu[i] = new Individu();
            for (int j = 0; j < arg.length; j++) {
                if (individus[i] != null && arg[j] != null) {
                    new_individu[i].add_value(individus[i].getValues()[id[j]]);
                }
            }
        }
        Relation res = new Relation(arg, new_individu);
        res.delete_doublon();
        return res;
    }
}