package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

/**
 * Wizytator zliczający wszystkie kroki scenariusza, również w podscenariuszach.
 */
public class CountStepsVisitor implements ScenarioVisitor {

    /** Liczba odwiedzonych kroków. */
    private int licznik = 0;

    /**
     * Odwiedza scenariusz. Scenariusz nie jest krokiem, więc nic nie liczy.
     * @param scenariusz odwiedzany scenariusz
     */
    @Override
    public void visit(Scenario scenariusz) {
        // scenariusz nie jest krokiem, więc nic nie liczymy
    }

    /**
     * Odwiedza krok i zwiększa licznik o jeden.
     * @param krok odwiedzany krok
     */
    @Override
    public void visit(Step krok) {
        licznik++;
    }

    /**
     * Zwraca liczbę zliczonych kroków.
     * @return liczba kroków
     */
    public int getCount() {
        return licznik;
    }
}