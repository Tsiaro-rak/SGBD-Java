import java.util.ArrayList;
import java.util.List;

public class Domaine {
    String[] types;
    List<Object> valeurs = new ArrayList<>();
    String type = null;
    int taille = 0;
    Boolean estValeur = false;

    public Domaine(String type) {
        if (check(type)) {
            this.type = type;
            return;
        }
        System.out.println("Type: " + type + " non disponible pour l'instant.");
        System.exit(1);
    }

    
    public Domaine(String name, int taille) {
        if (!name.equals("Varchar")) {
            System.out.println(name + " n'est pas accepté avec l'argument taille = " + taille);
            System.exit(1);
        }
        type = name;
        this.taille = taille;
    }

    public Domaine(Object[] valeurs) {
        for (int i = 0; i < valeurs.length; i++) {
            this.valeurs.add(valeurs[i]);
        }
        estValeur = true;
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

    public List<Object> getValeurs() {
        return valeurs;
    }

    public int getTaille() {
        return taille;
    }

}
