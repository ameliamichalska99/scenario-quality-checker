package pl.put.poznan.transformer.logic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.put.poznan.transformer.model.Scenario;

/**
 * Zamienia scenariusz zapisany w formacie JSON na model obiektowy.
 */
public class ScenarioJsonParser {

    /** Logger zapisujący przebieg działania klasy. */
    private static final Logger logger = LoggerFactory.getLogger(ScenarioJsonParser.class);

    /** Obiekt biblioteki Jackson odczytujący JSON. */
    private final ObjectMapper konwerter = new ObjectMapper();

    /** Tworzy parser scenariuszy. */
    public ScenarioJsonParser(){}

    /**
     * Tworzy obiekt scenariusza na podstawie tekstu w formacie JSON.
     * @param json scenariusz zapisany w formacie JSON
     * @return scenariusz wraz z krokami i podkrokami
     * @throws JsonProcessingException gdy JSON jest błędny lub nie pasuje do modelu
     */
    public Scenario parse(String json) throws JsonProcessingException {
        logger.debug("Odczytywany JSON: {}", json);

        Scenario scenariusz = konwerter.readValue(json, Scenario.class);
        if (scenariusz == null) {
            throw new IllegalArgumentException("Brak scenariusza w danych wejściowych");
        }

        logger.info("Wczytano scenariusz: {}", scenariusz.getTitle());
        return scenariusz;
    }
}