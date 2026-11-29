package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;
/**
 * Interfejs wizytatora dla scenariusza i kroków.
 */
public interface ScenarioVisitor {
    /**
     * Odwiedza scenariusz.
     * @param scenariusz odwiedzany scenariusz
     */
    void visit(Scenario scenariusz);
    /**
     * Odwiedza krok.
     * @param krok odwiedzany krok
     */
    void visit(Step krok);
}
