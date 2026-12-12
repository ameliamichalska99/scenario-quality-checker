package pl.put.poznan.transformer.logic;

import pl.put.poznan.transformer.logic.visitor.CountStepsVisitor;
import pl.put.poznan.transformer.logic.visitor.InvalidStepsVisitor;
import pl.put.poznan.transformer.logic.visitor.KeywordCountingVisitor;
import pl.put.poznan.transformer.logic.visitor.NumberedScenarioVisitor;
import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import java.util.List;

public class ScenarioQualityChecker {

    public int countSteps(Scenario scenariusz) {
        CountStepsVisitor visitor = new CountStepsVisitor();
        scenariusz.accept(visitor);
        return visitor.getCount();}

    public int countKeywordSteps(Scenario scenariusz) {
        KeywordCountingVisitor visitor = new KeywordCountingVisitor();
        scenariusz.accept(visitor);
        return visitor.getCount();}

    public List<Step> findInvalidSteps(Scenario scenariusz) {
        InvalidStepsVisitor visitor = new InvalidStepsVisitor();
        scenariusz.accept(visitor);
        return visitor.getInvalidSteps();}

    public String generateNumberedScenario(Scenario scenariusz) {
        NumberedScenarioVisitor visitor = new NumberedScenarioVisitor();
        scenariusz.accept(visitor);
        return visitor.getNumberedScenario();}

public Scenario limitLevel(Scenario scenariusz, int poziom) {
    ScenarioLevelLimiter limiter = new ScenarioLevelLimiter();
    return limiter.limitLevel(scenariusz, poziom);}}