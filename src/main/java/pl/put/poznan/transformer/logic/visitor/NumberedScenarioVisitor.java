package pl.put.poznan.transformer.logic.visitor;
import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import java.util.List;

/**
 * Wizytator tworzący tekst scenariusza z numeracją kroków.
 */
public class NumberedScenarioVisitor implements ScenarioVisitor {

    /** Ponumerowany tekst scenariusza. */
    private String wynik ="";

    /**
     * Odwiedza scenariusz i numeruje jego kroki.
     * @param scenariusz analizowany scenariusz
     */
    @Override
    public void visit(Scenario scenariusz) {
        wynik ="";
        if (scenariusz ==null) {
            return;}
        if (scenariusz.getTitle() != null && !scenariusz.getTitle().isEmpty()) {
            wynik =wynik +"Tytuł: " +scenariusz.getTitle() +"\n"; }
        if (scenariusz.getActors() != null && !scenariusz.getActors().isEmpty()) {
            wynik =wynik+ "Aktorzy: " +String.join(", ", scenariusz.getActors()) +"\n"; }
        if (scenariusz.getSystemActor() != null && !scenariusz.getSystemActor().isEmpty()) {
            wynik =wynik +"Aktor systemowy: " +scenariusz.getSystemActor()+"\n"; }

        numberSteps(scenariusz.getSteps(), "", 0);
    }

    /**
     * Odwiedza krok.
     * @param krok odwiedzany krok
     */
    @Override
    public void visit(Step krok) {}

    /**
     * Rekurencyjnie numeruje kroki i podkroki.
     * @param kroki lista kroków
     * @param prefiks prefiks numeru
     * @param poziom poziom zagnieżdżenia
     */
    private void numberSteps(List<Step> kroki, String prefiks, int poziom) {
        if (kroki == null) {
            return;}
        int numer = 1;
        for (Step krok :kroki) {
            if (krok ==null) {
                continue;}
            String numerKroku = prefiks +numer +".";
            String tekst = "";
            if (krok.getText() != null) {
                tekst = krok.getText().trim();}
            for (int i =0; i < poziom; i++) {
                wynik = wynik +"  ";
            }
            wynik = wynik +numerKroku + " " +tekst +"\n";
            numberSteps(krok.getSubSteps(), numerKroku, poziom + 1);
            numer++;
        }
    }

    /**
     * Zwraca ponumerowany scenariusz.
     * @return tekst scenariusza
     */
    public String getNumberedScenario() {
        return wynik.trim();
    }
}