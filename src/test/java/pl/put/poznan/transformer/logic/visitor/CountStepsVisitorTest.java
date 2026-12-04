package pl.put.poznan.transformer.logic.visitor;

import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testy zliczania kroków scenariusza.
 */
public class CountStepsVisitorTest {

    @Test
    public void shouldReturnZeroForEmptyScenario() {
        Scenario scenariusz = new Scenario();
        CountStepsVisitor wizytator = new CountStepsVisitor();

        scenariusz.accept(wizytator);

        assertEquals(0, wizytator.getCount());
    }

    @Test
    public void shouldCountMainSteps() {
        Scenario scenariusz = new Scenario();
        scenariusz.getSteps().add(new Step());
        scenariusz.getSteps().add(new Step());
        scenariusz.getSteps().add(new Step());
        CountStepsVisitor wizytator = new CountStepsVisitor();

        scenariusz.accept(wizytator);

        assertEquals(3, wizytator.getCount());
    }

    @Test
    public void shouldCountSubSteps() {
        Scenario scenariusz = new Scenario();
        Step krok = new Step();
        krok.getSubSteps().add(new Step());
        krok.getSubSteps().add(new Step());
        scenariusz.getSteps().add(new Step());
        scenariusz.getSteps().add(krok);
        CountStepsVisitor wizytator = new CountStepsVisitor();

        scenariusz.accept(wizytator);

        assertEquals(4, wizytator.getCount());
    }

    @Test
    public void shouldCountDeeplyNestedSteps() {
        Scenario scenariusz = new Scenario();
        Step pierwszy = new Step();
        Step drugi = new Step();
        Step trzeci = new Step();
        pierwszy.getSubSteps().add(drugi);
        drugi.getSubSteps().add(trzeci);
        scenariusz.getSteps().add(pierwszy);
        CountStepsVisitor wizytator = new CountStepsVisitor();

        scenariusz.accept(wizytator);

        assertEquals(3, wizytator.getCount());
    }
}