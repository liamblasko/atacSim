
package it.maltempo.atacsim.util;

import it.maltempo.atacsim.objs.Train;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public final class DateHelper {

    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input non valido! Inserire un numero intero.");
            }
        }
    }

    public static LocalDateTime buildLocalDateTime() {
        int anno, mese, giorno, ora, minuto;

        do {
            anno = readInt("Anno: ");
            if (anno < 0 || anno > 9999)
                System.out.println("Anno non valido!");
        } while (anno < 0 || anno > 9999);

        do {
            mese = readInt("Mese: ");
            if (mese < 1 || mese > 12)
                System.out.println("Mese non valido!");
        } while (mese < 1 || mese > 12);

        do {
            giorno = readInt("Giorno: ");
            if (giorno < 1 || giorno > YearMonth.of(anno, mese).lengthOfMonth())
                System.out.println("Giorno non valido!");
        } while (giorno < 1 || giorno > YearMonth.of(anno, mese).lengthOfMonth());

        do {
            ora = readInt("Ora: ");
            if (ora < 0 || ora > 23)
                System.out.println("Ora non valida!");
        } while (ora < 0 || ora > 23);

        do {
            minuto = readInt("Minuto: ");
            if (minuto < 0 || minuto > 59)
                System.out.println("Minuto non valido!");
        } while (minuto < 0 || minuto > 59);

        return LocalDateTime.of(anno, mese, giorno, ora, minuto);
    }

    public static String formatDate(LocalDateTime date) {
        return date.format(formatter);
    }

    public static LocalDateTime parseDate(String date) {
        return LocalDateTime.parse(date, formatter);
    }

    public static Duration getHowOld(Train train) {
        return Duration.between(
                train.getRegistrationDate(),
                LocalDateTime.now()
        );
    }
}
