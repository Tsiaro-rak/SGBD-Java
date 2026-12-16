import java.util.Scanner;

public class Interface {
    public void start() {
        Scanner scan = new Scanner(System.in);
        String option = "start";
        while (!option.equals("stop")) {
            System.out.print("Angona>");
            option = scan.next();
            option = Parseur.validerRequete(option);
            if (option.startsWith("Fahadisoana")) {
                System.out.println(option);
            }
        }
        scan.close();
    }
}

