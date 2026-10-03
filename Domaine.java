public class Domaine {
    String[] types;
    Object[] valeurs = new Object[1];
    String type = null;
    int taille = 0;
    Boolean estValeur = false;

    public Domaine(String type) {
        if (type.equals("Varchar")) {
            return;
        }
        if (check(type)) {
            this.type = type;
            System.out.println("domaine de type " + type + " défini.");
            return;
        }
        System.out.println("Type: " + type + " non disponible.");
    }

    public Domaine(String name, int taille) {
        if (!name.equals("Varchar")) {
            return;
        }
        type = name;
        this.taille = taille;
    }

    public Domaine(String type, Object[] valeurs) {
        if (check(type)) {
            for (int i = 0; i < valeurs.length; i++) {
                if (type.equals(valeurs[i].getClass().getSimpleName())
                        || type.equals("Varchar") && valeurs[i].getClass().getSimpleName().equals("String")) {
                    addValue(valeurs[i]);
                }
            }
            estValeur = true;
        }
    }

    public Boolean check(String type) {
        setTypes();
        for (int i = 0; i < types.length; i++) {
            if (type.equals(types[i]) && types[i] != null) {
                return true;
            }
        }
        return false;
    }

    public void addValue(Object obj) {
        for (int i = 0; i < valeurs.length; i++) {
            if (valeurs[i] == null) {
                valeurs[i] = obj;
                Object[] tmp = new Object[valeurs.length + 1];
                for (int j = 0; j < valeurs.length; j++) {
                    tmp[j] = valeurs[j];
                }
                valeurs = tmp;
                return;
            }
        }
    }

    public void setTypes() {
        types = new String[6];
        types[0] = "Varchar";
        types[1] = "Integer";
        types[2] = "Double";
        types[3] = "Boolean";
        types[4] = "Date";
    }

    public String getType() {
        if (type == null) {
            System.out.println("type vide.");
            return "null";
        }
        return type;
    }

    public Boolean getEstValeur() {
        return estValeur;
    }

    public Object[] getValeurs() {
        return valeurs;
    }

    public int getTaille() {
        return taille;
    }

}
