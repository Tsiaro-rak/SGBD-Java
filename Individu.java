import java.util.ArrayList;
import java.util.List;

public class Individu {
    List<Object> values = new ArrayList<>();

    public Individu(List<Object> values) {
        this.values = values;
    }

    public Individu() {

    }

    public List<Object> getValues() {
        return values;
    }

    
    public void setValues(List<Object> values) {
        this.values = values;
    }
}
