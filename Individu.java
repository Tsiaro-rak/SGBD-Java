public class Individu {
    Object[] values = new Object[1];

    public Individu() {

    }

    public Individu(Object[] values) {
        this.values = new Object[values.length];
        for (int i = 0; i < values.length; i++) {
            this.values[i] = values[i];
        }
    }

    public void add_value(Object obj) {
        if (obj == null) {
            return;
        }
        for (int i = 0; i < values.length; i++) {
            if (values[i] == null) {
                values[i] = obj;
                Object[] tmp = new Object[values.length + 1];
                for (int j = 0; j < values.length; j++) {
                    tmp[j] = values[j];
                }
                values = tmp;
                return;
            }
        }
    }

    public Object[] getValues() {
        return this.values;
    }

    public int count_values() {
        int res = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) {
                res++;
            }
        }
        return res;
    }
}
