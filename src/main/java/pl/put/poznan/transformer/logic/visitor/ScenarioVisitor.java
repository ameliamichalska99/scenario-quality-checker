package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;
/**
 * Interfejs wizytatora dla elementów scenariusza.
 * Określa metody potrzebne do odwiedzenia całego scenariusza
 * oraz pojedynczego kroku.
 * Klasy implementujące ten interfejs mogą wykonywać na tych
 * elementach różne operacje, na przykład zliczanie kroków.
 */
public interface ScenarioVisitor {
    /**
     * Odwiedza scenariusz.
     * @param scenariusz odwiedzany scenariusz
     */
    void visit(Scenario scenariusz);
    /**
     * Odwiedza pojedynczy krok scenariusza.
     * @param krok odwiedzany krok
     */
    void visit(Step krok);
}