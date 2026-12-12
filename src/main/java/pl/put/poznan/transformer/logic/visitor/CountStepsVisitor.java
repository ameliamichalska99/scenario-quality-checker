package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

/**
 * Wizytator służący do zliczania wszystkich kroków scenariusza.
 * Zlicza zarówno kroki główne, jak i kroki znajdujące się
 * na kolejnych poziomach zagnieżdżenia.
 */
public class CountStepsVisitor implements ScenarioVisitor {

    /** Liczba kroków odwiedzonych przez wizytatora. */
    private int licznik = 0;

    /**
     * Odwiedza scenariusz.
     * Sam scenariusz nie jest krokiem, dlatego licznik
     * nie jest tutaj zwiększany.
     * @param scenariusz odwiedzany scenariusz
     */
    @Override
    public void visit(Scenario scenariusz) {
        // scenariusz nie jest krokiem, więc nic nie liczymy
    }

    /**
     * Odwiedza pojedynczy krok i zwiększa licznik o jeden.
     * @param krok odwiedzany krok
     */
    @Override
    public void visit(Step krok) {
        licznik++;
    }

    /**
     * Zwraca liczbę wszystkich zliczonych kroków.
     * @return liczba zliczonych kroków
     */
    public int getCount() {
        return licznik;
    }
}