/*
Author: Lucas Alim Roll Sanz
Lehrer: G. Jarz
Projekt: Waschanlage
 */
import java.util.ArrayList;
import java.util.List;

public class Warteschlange {
    private static final int MAX_GROESSE = 10;
    private List<Auto> schlange;

    public Warteschlange() {
        this.schlange = new ArrayList<>();
    }

    // Auto hinten anstellen
    public boolean einreihen(Auto auto) {
        if (schlange.size() >= MAX_GROESSE) {
            System.out.println("Die Schlange ist voll! " + auto + " kann nicht einreihen.");
            return false;
        }
        schlange.add(auto);
        System.out.println(auto + " hat sich angestellt. Position: " + schlange.size());
        return true;
    }

    // Erstes Auto einfahren lassen (aus der Schlange entfernen)
    public Auto einfahren() {
        if (schlange.isEmpty()) {
            System.out.println("Die Schlange ist leer. Kein Auto zum Einfahren.");
            return null;
        }
        Auto auto = schlange.remove(0);
        System.out.println(auto + " fährt in die Waschanlage ein. Alle anderen rücken auf.");
        return auto;
    }

    // Auto anhand Kennzeichen aus der Schlange entfernen (nach Hause fahren)
    public boolean verlassen(String kennzeichen) {
        for (int i = 0; i < schlange.size(); i++) {
            if (schlange.get(i).getKennzeichen().equalsIgnoreCase(kennzeichen)) {
                Auto entfernt = schlange.remove(i);
                System.out.println(entfernt + " hat die Schlange verlassen und fährt nach Hause.");
                return true;
            }
        }
        System.out.println("Kein Auto mit Kennzeichen '" + kennzeichen + "' gefunden.");
        return false;
    }

    // Schlange anzeigen
    public void anzeigen() {
        if (schlange.isEmpty()) {
            System.out.println("Die Schlange ist leer.");
            return;
        }
        System.out.println("--- Warteschlange (" + schlange.size() + "/" + MAX_GROESSE + ") ---");
        for (int i = 0; i < schlange.size(); i++) {
            String marker = (i == 0) ? " <-- nächstes" : "";
            System.out.println("  " + (i + 1) + ". " + schlange.get(i) + marker);
        }
        System.out.println("---------------------------");
    }

    public boolean istVoll() {
        return schlange.size() >= MAX_GROESSE;
    }

    public boolean istLeer() {
        return schlange.isEmpty();
    }

    public int getGroesse() {
        return schlange.size();
    }
}
