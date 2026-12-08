package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import java.util.ArrayList;
import java.util.List;

/**
 * Wizytator wyszukujący kroki, które nie zaczynają się od aktora.
 * Słowa kluczowe IF, ELSE i FOR EACH na początku kroku są pomijane.
 */
public class InvalidStepsVisitor implements ScenarioVisitor {

    /** Słowa kluczowe, które pomijamy na początku kroku. */
    private static final String[] SLOWA_KLUCZOWE = {"IF", "ELSE", "FOR EACH"};

    /** Aktorzy scenariusza (razem z aktorem systemowym). */
    private List<String> aktorzy = new ArrayList<>();
    /** Znalezione błędne kroki. */
    private List<Step> bledneKroki = new ArrayList<>();

    /**
     * Zapamiętuje aktorów scenariusza.
     * @param scenariusz odwiedzany scenariusz
     */
    @Override
    public void visit(Scenario scenariusz) {
        aktorzy = new ArrayList<>();
        if (scenariusz.getActors() != null) {
            aktorzy.addAll(scenariusz.getActors());
        }
        if (scenariusz.getSystemActor() != null) {
            aktorzy.add(scenariusz.getSystemActor());
        }
    }

    /**
     * Sprawdza czy krok zaczyna się od aktora, jeśli nie to dodaje go do listy.
     * @param krok odwiedzany krok
     */
    @Override
    public void visit(Step krok) {
        String tekst = krok.getText();
        if (tekst == null) {
            tekst = "";
        }
        tekst = pominSlowoKluczowe(tekst.trim());

        boolean poprawny = false;
        for (String aktor : aktorzy) {
            if (aktor != null && !aktor.isEmpty() && tekst.startsWith(aktor)) {
                poprawny = true;
                break;
            }
        }
        if (!poprawny) {
            bledneKroki.add(krok);
        }
    }

    /**
     * Usuwa słowo kluczowe (i ewentualny dwukropek) z początku tekstu.
     * @param tekst tekst kroku
     * @return tekst bez słowa kluczowego
     */
    private String pominSlowoKluczowe(String tekst) {
        for (String slowo : SLOWA_KLUCZOWE) {
            if (tekst.startsWith(slowo)) {
                String reszta = tekst.substring(slowo.length());
                if (reszta.startsWith(":")) {
                    reszta = reszta.substring(1);
                }
                return reszta.trim();
            }
        }
        return tekst;
    }

    /**
     * Zwraca listę kroków, które nie zaczynają się od aktora.
     * @return lista błędnych kroków (pusta jeśli wszystkie są poprawne)
     */
    public List<Step> getInvalidSteps() {
        return bledneKroki;
    }
}
