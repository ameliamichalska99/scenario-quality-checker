package pl.put.poznan.transformer.rest;

import org.springframework.web.bind.annotation.*;
import pl.put.poznan.transformer.model.Scenario;

/**
 * Kontroler REST scenariusza.
 */
@RestController
@RequestMapping("/scenario")
public class ScenarioQualityCheckerController{

    /**
     * Pobiera scenariusz przesłany w JSON.
     * @param scenariusz przesłany scenariusz
     * @return otrzymany scenariusz
     */
    @PostMapping
    public Scenario post(@RequestBody Scenario scenariusz){
        return scenariusz;
    }
}