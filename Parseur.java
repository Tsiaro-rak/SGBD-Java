public class Parseur {
    public static String validerRequete(String ligneBrute) {
        if (ligneBrute == null || ligneBrute.equals("")) {
            return "Fahadisoana : tsy misy soratra.";
        }

        if (!ligneBrute.endsWith(";")) {
            return "Fahadisoana tsy ampy ';' amin'ny farany.";
        }
        if (ligneBrute.substring(0 ,ligneBrute.length() - 1).equalsIgnoreCase("miala")) {  
            return "stop";
        }
        return ligneBrute;
        
    }
}
