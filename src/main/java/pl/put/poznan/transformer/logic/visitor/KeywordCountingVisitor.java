package pl.put.poznan.transformer.logic.visitor;
import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;
/**
 * Wizytator zliczający kroki zaczynające się od IF,ELSE lub FOR EACH.
 */
public class KeywordCountingVisitor implements ScenarioVisitor {
    /** Licznik znalezionych kroków. */
    private int licznik =0;

    /**
     * Odwiedza scenariusz.
     * @param scenariusz analizowany scenariusz
     */
    @Override
    public void visit(Scenario scenariusz) { }

    /**
     * Odwiedza krok i zlicza słowa kluczowe.
     * @param krok odwiedzany krok
     */
    @Override
    public void visit(Step krok) {
        if (krok ==null || krok.getText() ==null) {
            return;}

        String tekst = krok.getText().trim();
        if (startsWithKeyword(tekst, "IF") ||startsWithKeyword(tekst, "ELSE")|| startsWithKeyword(tekst, "FOR EACH")) {
            licznik++;}
    }

    /**
     * Zwraca liczbę kroków ze słowami kluczowymi.
     * @return liczba kroków
     */
    public int getCount() {
        return licznik;}

    /**
     * Sprawdza, czy tekst zaczyna się od podanego słowa kluczowego.
     * @param tekst tekst kroku
     * @param slowo szukane słowo kluczowe
     * @return true, jeśli tekst zaczyna się od tego słowa
     */
    private boolean startsWithKeyword(String tekst, String slowo) {
        if (!tekst.startsWith(slowo)) {
            return false;
        }
        if (tekst.length() ==slowo.length()) {
            return true;    }
        char znak =tekst.charAt(slowo.length());
        return !Character.isLetterOrDigit(znak);
    }

}
