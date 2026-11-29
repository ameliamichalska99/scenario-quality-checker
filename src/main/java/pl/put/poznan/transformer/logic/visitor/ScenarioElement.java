package pl.put.poznan.transformer.logic.visitor;
/**
 * Interfejs elementu scenariusza przyjmujący wizytatora.
 */
public interface ScenarioElement {
    /**
     * Przyjmuje wizytatora.
     * @param wizytator wykonujący operację
     */
    void accept(ScenarioVisitor wizytator);

}
