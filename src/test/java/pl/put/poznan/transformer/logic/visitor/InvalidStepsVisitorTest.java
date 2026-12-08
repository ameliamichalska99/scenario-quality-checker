package pl.put.poznan.transformer.logic.visitor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InvalidStepsVisitorTest {

    private Scenario scenariusz;
    private InvalidStepsVisitor wizytator;

    private Step krok(String tekst) {
        Step krok = new Step();
        krok.setText(tekst);
        return krok;
    }

    private List<Step> sprawdz() {
        scenariusz.accept(wizytator);
        return wizytator.getInvalidSteps();
    }

    @BeforeEach
    void setUp() {
        scenariusz = new Scenario();
        scenariusz.setTitle("Dodanie książki");
        scenariusz.setActors(new ArrayList<>(Arrays.asList("Bibliotekarz")));
        scenariusz.setSystemActor("System");
        wizytator = new InvalidStepsVisitor();
    }

    @Test
    void wszystkieKrokiPoprawneDajaPustaListe() {
        scenariusz.getSteps().add(krok("Bibliotekarz wybiera opcje dodania nowej pozycji książkowej"));
        scenariusz.getSteps().add(krok("System informuje o poprawnym dodaniu książki."));

        assertTrue(sprawdz().isEmpty());
    }

    @Test
    void krokOdAktoraJestPoprawny() {
        scenariusz.getSteps().add(krok("Bibliotekarz podaje dane książki."));

        assertTrue(sprawdz().isEmpty());
    }

    @Test
    void krokOdAktoraSystemowegoJestPoprawny() {
        scenariusz.getSteps().add(krok("System prezentuje zdefiniowane egzemplarze"));

        assertTrue(sprawdz().isEmpty());
    }

    @Test
    void krokZeSlowemKluczowymIAktoremJestPoprawny() {
        scenariusz.getSteps().add(krok("IF: Bibliotekarz pragnie dodać egzemplarze książki"));

        assertTrue(sprawdz().isEmpty());
    }

    @Test
    void krokBezAktoraJestNaLiscie() {
        Step zly = krok("Wyświetla się formularz.");
        scenariusz.getSteps().add(krok("Bibliotekarz wybiera opcje dodania nowej pozycji książkowej"));
        scenariusz.getSteps().add(zly);

        List<Step> wynik = sprawdz();

        assertEquals(1, wynik.size());
        assertSame(zly, wynik.get(0));
    }

    @Test
    void bledneKrokiWPodscenariuszuTezSaNaLiscie() {
        Step zlyGleboko = krok("Formularz się zamyka.");
        Step forEach = krok("FOR EACH egzemplarz:");
        forEach.getSubSteps().add(krok("Bibliotekarz wybiera opcję dodania egzemplarza"));
        forEach.getSubSteps().add(zlyGleboko);

        Step ifKrok = krok("IF: Bibliotekarz pragnie dodać egzemplarze książki");
        ifKrok.getSubSteps().add(krok("System prezentuje zdefiniowane egzemplarze"));
        ifKrok.getSubSteps().add(forEach);
        scenariusz.getSteps().add(ifKrok);

        List<Step> wynik = sprawdz();

        // "FOR EACH egzemplarz:" po pominięciu słowa kluczowego nie zaczyna się od aktora
        assertEquals(2, wynik.size());
        assertTrue(wynik.contains(forEach));
        assertTrue(wynik.contains(zlyGleboko));
    }

    @Test
    void kilkaBlednychKrokowWszystkieZwrocone() {
        Step zly1 = krok("Wyświetla się formularz.");
        Step zly2 = krok("Dane zostają zapisane.");
        scenariusz.getSteps().add(zly1);
        scenariusz.getSteps().add(krok("Bibliotekarz podaje dane książki."));
        scenariusz.getSteps().add(zly2);

        List<Step> wynik = sprawdz();

        assertEquals(Arrays.asList(zly1, zly2), wynik);
    }
}
