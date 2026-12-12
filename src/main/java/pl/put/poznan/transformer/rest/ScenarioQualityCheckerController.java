package pl.put.poznan.transformer.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import pl.put.poznan.transformer.logic.ScenarioQualityChecker;
import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/scenario")
public class ScenarioQualityCheckerController {

    private static final Logger logger =
            LoggerFactory.getLogger(ScenarioQualityCheckerController.class);

    private final ScenarioQualityChecker checker = new ScenarioQualityChecker();

    @PostMapping("/count")
    public int countSteps(@RequestBody Scenario scenariusz) {
        logger.info("Zliczanie krokow");
        logger.debug("Scenariusz: {}", scenariusz.getTitle());

        return checker.countSteps(scenariusz);}

    @PostMapping("/keywords")
    public int countKeywordSteps(@RequestBody Scenario scenariusz) {
        logger.info("Zliczanie slow kluczowych");
        logger.debug("Scenariusz: {}", scenariusz.getTitle());

        return checker.countKeywordSteps(scenariusz);}

    @PostMapping("/invalid")
    public List<Step> findInvalidSteps(@RequestBody Scenario scenariusz) {
        logger.info("Wyszukiwanie blednych krokow");
        logger.debug("Scenariusz: {}", scenariusz.getTitle());

        return checker.findInvalidSteps(scenariusz);}

    @PostMapping("/numbered")
    public Map<String, String> generateNumberedScenario(@RequestBody Scenario scenariusz) {
        logger.info("Numerowanie scenariusza");
        logger.debug("Scenariusz: {}", scenariusz.getTitle());

        return Map.of("scenario", checker.generateNumberedScenario(scenariusz));}

    @PostMapping("/limit")
    public Scenario limitLevel(@RequestBody Scenario scenariusz,
                               @RequestParam("level") int poziom) {
        logger.info("Ograniczanie poziomu scenariusza");
        logger.debug("Scenariusz: {}, poziom: {}", scenariusz.getTitle(), poziom);

        return checker.limitLevel(scenariusz, poziom);}
}