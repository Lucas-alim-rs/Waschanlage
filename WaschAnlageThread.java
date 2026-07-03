/*
Author: Lucas Alim Roll Sanz
Lehrer: G. Jarz
Projekt: Waschanlage
 */
public class WaschAnlageThread implements Runnable {
    private Warteschlange warteschlange;
    private volatile boolean aktiv;
    private int intervallSekunden;

    public WaschAnlageThread(Warteschlange warteschlange, int intervallSekunden) {
        this.warteschlange = warteschlange;
        this.aktiv = true;
        this.intervallSekunden = intervallSekunden;
    }

    @Override
    public void run() {
        System.out.println("\n Automatische Abarbeitung gestartet (alle " + intervallSekunden + " Sek.)");
        while (aktiv) {
            try {
                Thread.sleep(intervallSekunden * 1000L);
                if (!warteschlange.istLeer()) {
                    System.out.println("\n Nächstes Auto wird abgearbeitet:");
                    Auto gewaschen = warteschlange.einfahren();
                    if (gewaschen != null) {
                        System.out.println( gewaschen + " wurde gewaschen!");
                        warteschlange.anzeigen();
                    }
                } else {
                    System.out.println("Schlange ist leer. Warte auf neue Autos...");
                }
            } catch (InterruptedException e) {
                System.out.println("Thread wurde unterbrochen.");
                aktiv = false;
            }
        }
        System.out.println("Automatische Abarbeitung beendet.");
    }

    public void stoppen() {
        aktiv = false;
    }
}
