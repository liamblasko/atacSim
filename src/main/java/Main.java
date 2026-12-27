import it.maltempo.atacsim.objs.Depot;
import it.maltempo.atacsim.util.MenuUtil;

import java.util.Scanner;


public class Main {
    private static String ver = "0-27-12-26";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.printf("Benvento in AtacSim! versione %s\n",ver);

        if (!Depot.isInitialized()) {
            String name = null;
            String address = null;
            System.out.println("Prima di cominciare inserisci i dati del tuo deposito:");
            while(name == null) {
                System.out.print("inserisci il nome del tuo deposito: ");
                name = scanner.nextLine();
            }
            while(address == null) {
                System.out.print("inserisci l'indirizzo del tuo deposito: ");
                address = scanner.nextLine();
            }
            Depot.initialize(name, address);
        }
        do {
            System.out.println("""
                    Seleziona una delle seguenti operazioni:
                    1) Controlla il Deposito
                    2) Aggiungi un Treno al Deposito
                    3) Rottama un Treno
                    
                    4) Esci da AtacSim""");
            MenuUtil.parseInput(scanner.nextLine());
        } while (MenuUtil.exit);
        
    }
}
