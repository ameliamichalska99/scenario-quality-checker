package pl.put.poznan.transformer.logic;

import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import java.util.ArrayList;
import java.util.List;

/**
 * Ogranicza scenariusz do wybranego poziomu zagnieżdżenia kroków.
 */
public class ScenarioLevelLimiter {

    /**
     * Zwraca kopię scenariusza przyciętą do podanego poziomu.
     * @param scenariusz oryginalny scenariusz
     * @param poziom maksymalny poziom (1 to tylko kroki główne)
     * @return nowy scenariusz
     */
    public Scenario limitLevel(Scenario scenariusz, int poziom) {
        Scenario nowy = new Scenario();
        nowy.setTitle(scenariusz.getTitle());
        nowy.setActors(new ArrayList<>(scenariusz.getActors()));
        nowy.setSystemActor(scenariusz.getSystemActor());
        nowy.setSteps(kopiuj(scenariusz.getSteps(), 1, poziom));
        return nowy;
    }

    private List<Step> kopiuj(List<Step> kroki, int aktualny, int poziom) {
        List<Step> nowe = new ArrayList<>();
        if (aktualny > poziom) {
            return nowe;
        }
        for (Step krok : kroki) {
            Step nowy = new Step();
            nowy.setText(krok.getText());
            nowy.setSubSteps(kopiuj(krok.getSubSteps(), aktualny + 1, poziom));
            nowe.add(nowy);
        }
        return nowe;
    }
}
