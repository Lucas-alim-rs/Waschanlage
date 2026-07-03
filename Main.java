/*
Author: Lucas Alim Roll Sanz
Lehrer: G. Jarz
Projekt: Waschanlage
 */
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Warteschlange warteschlange = new Warteschlange();
    private static Thread waschThread = null;
    private static WaschAnlageThread waschRunnable = null;

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   AUTOWASCHANLAGE - VERWALTUNG  ");
        System.out.println("=================================");

        boolean laufen = true;
        while (laufen) {
            zeigeMenu();
            int wahl = leseInt("Auswahl: ");

            switch (wahl) {
                case 1 -> autoAnstellen();
                case 2 -> warteschlange.einfahren();
                case 3 -> autoVerlassen();
                case 4 -> warteschlange.anzeigen();
                case 5 -> threadStarten();
                case 6 -> threadStoppen();
                case 0 -> {
                    threadStoppen();
                    System.out.println("Programm beendet. Auf Wiedersehen!");
                    laufen = false;
                }
                default -> System.out.println("Ungueltige Eingabe. Bitte erneut versuchen.");
            }
        }
        scanner.close();
    }

    private static void zeigeMenu() {
        System.out.println();
        System.out.println("________ MENU ________");
        System.out.println("1 - Auto anstellen");
        System.out.println("2 - Naechstes Auto einfahren lassen");
        System.out.println("3 - Auto verlaesst die Schlange");
        System.out.println("4 - Schlange anzeigen");
        System.out.println("5 - Automatik starten");
        System.out.println("6 - Automatik stoppen");
        System.out.println("0 - Beenden");
        System.out.println("_____________________");

        if (waschThread != null && waschThread.isAlive()) {
            System.out.println("[Automatik läuft...]");
        }
    }

    private static void autoAnstellen() {
        System.out.print("Kennzeichen: ");
        String kennzeichen = scanner.nextLine().trim().toUpperCase();
        System.out.print("Farbe: ");
        String farbe = scanner.nextLine().trim();

        if (kennzeichen.isEmpty() || farbe.isEmpty()) {
            System.out.println("Eingabe ungültig. Abgebrochen.");
            return;
        }

        Auto auto = new Auto(kennzeichen, farbe);
        warteschlange.einreihen(auto);
    }

    private static void autoVerlassen() {
        System.out.print("Kennzeichen des Autos, das die Schlange verlassen soll: ");
        String kennzeichen = scanner.nextLine().trim().toUpperCase();
        warteschlange.verlassen(kennzeichen);
    }

    private static void threadStarten() {
        if (waschThread != null && waschThread.isAlive()) {
            System.out.println("Automatik läuft bereits.");
            return;
        }
        int sekunden = leseInt("Intervall in Sekunden (z.B. 3): ");
        if (sekunden <= 0) sekunden = 3;

        waschRunnable = new WaschAnlageThread(warteschlange, sekunden);
        waschThread = new Thread(waschRunnable);
        waschThread.setDaemon(true);
        waschThread.start();
    }

    private static void threadStoppen() {
        if (waschThread != null && waschThread.isAlive()) {
            waschRunnable.stoppen();
            waschThread.interrupt();
            System.out.println("Automatik wird gestoppt...");
        } else {
            System.out.println("Automatik läuft nicht.");
        }
    }

    // Hilfsmethode: Zahl einlesen mit Fehlerbehandlung
    private static int leseInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String zeile = scanner.nextLine().trim();
                return Integer.parseInt(zeile);
            } catch (NumberFormatException e) {
                System.out.println("Bitte eine gültige Zahl eingeben.");
            }
        }
    }
}
