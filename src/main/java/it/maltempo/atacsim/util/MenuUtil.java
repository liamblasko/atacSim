package it.maltempo.atacsim.util;

import it.maltempo.atacsim.objs.Depot;
import it.maltempo.atacsim.objs.Train;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Scanner;

public class MenuUtil {
    public static boolean exit = true;
    private static Scanner scanner = new Scanner(System.in);
    public static void parseInput(String input) {

        switch (input) {
            case "1": printDepotAll(); return;
            case "2": addTrainToDepot(); return;
            case "3": removeTrainFromDepot(); return;
            case "4": exit = false; return;
            default: illegalCommandResponse(input);
        }
    }

    private static void illegalCommandResponse(String input) {
        System.out.printf("""
                '%s' non è un comando riconosciuto
                inserisci uno dei numerali mostrati a schermo:
                """, input);
    }

    private static void printDepotDetail() {
        Depot depot = Depot.getInstance();
        System.out.printf("""
                Nome Deposito: %s
                Indirizzo: %s
                Treni disponibili nel deposito:
                """,depot.getName(), depot.getAddress());
    }

    private static void printDepotContent() {
        Depot.getInstance().getTrains().forEach((n,t) -> {
            System.out.printf("""
                    ***
                    Modello: %s
                    Matricola: %s
                    Data immatricolazione: %s
                    """,t.getModel(), t.getRegistrationNumber(), t.getRegistrationDate());
        });
        System.out.println("***");
    }

    private static void printDepotAll() {
        printDepotDetail();
        if (!Depot.getInstance().getTrains().isEmpty())
            printDepotContent();
        else
            System.out.println("Nessuno!\n");
    }

    public static boolean askUserConfirm(String message) {
        System.out.printf("%s\n",message);
        String answer = "";
        while (!answer.equalsIgnoreCase("N") && !answer.equalsIgnoreCase("S")) {
            System.out.print("Sei sicuro di voler eseguire questa operazione? S/N: ");
            answer = scanner.nextLine();
        }
        return switch (answer) {
            case "S", "s" -> true;
            case "N", "n" -> false;
            default -> throw new RuntimeException("Received input from user that is deemed neither 'yes' nor 'no'");
        };
    }

    private static void addTrainToDepot() {
        String registrationNumber = null;
        String model = null;
        LocalDateTime registrationDate = null;
        System.out.println("Inserisci i dati del treno che vuoi aggiungere al deposito: ");
        while (model == null) {
            System.out.print("Modello: ");
            model = scanner.nextLine();
        }
        while (registrationNumber == null) {
            System.out.print("Matricola: ");
            registrationNumber = scanner.nextLine();
        }
        while (registrationDate == null) {
            System.out.println("Data immatricolazione:");
            registrationDate = DateHelper.buildLocalDateTime();
        }

        if (askUserConfirm(String.format("""
                Stai per aggiungere il seguente treno al deposito:
                Modello: %s
                Matricola: %s
                Data immaricolazione: %s""", registrationNumber, model, DateHelper.formatDate(registrationDate))))
            Depot.getInstance().addTrain(new Train(registrationNumber,model,registrationDate));
    }

    private static void removeTrainFromDepot() {
        if (Depot.getInstance().getTrains().isEmpty()) {
            System.out.println("Il deposito è vuoto! Cosa pensi di rottamare?");
            return;
        }
        System.out.println("Quale treno vuoi rimuovere?");
        printDepotContent();
        Optional<Train> trainToRemove = Optional.empty();
        while (trainToRemove.isEmpty()) {
            System.out.print("inserisci la matricola del treno che vuoi rimuovere: ");
            trainToRemove = Depot.getInstance().getTrain(scanner.nextLine());
        }
        if (askUserConfirm(String.format("""
                Stai per rimuovere il seguente treno dal deposito:
                Modello: %s
                Matricola: %s
                Data immaricolazione: %s""", trainToRemove.get().getModel(), trainToRemove.get().getRegistrationNumber(), DateHelper.formatDate(trainToRemove.get().getRegistrationDate())))) {
            Depot.getInstance().removeTrain(trainToRemove.get());
        }


    }


}
