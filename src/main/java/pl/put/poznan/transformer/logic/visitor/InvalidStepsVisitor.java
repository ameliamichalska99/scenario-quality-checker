package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import java.util.ArrayList;
import java.util.List;

public class InvalidStepsVisitor implements ScenarioVisitor {

    private static final String[] SLOWA_KLUCZOWE = {"IF", "ELSE", "FOR EACH"};
    private List<String> aktorzy = new ArrayList<>();
    private List<Step> bledneKroki = new ArrayList<>();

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

    @Override
    public void visit(Step krok) {
        String tekst = krok.getText();
        if (tekst == null) {
            tekst = "";
        }
        tekst = pominSlowoKluczowe(tekst.trim());

        boolean poprawny = false;
        for (String aktor : aktorzy) {
            if (aktor != null && !aktor.isEmpty() && zaczynaSieOd(tekst, aktor)) {
                poprawny = true;
                break;
            }
        }
        if (!poprawny) {
            bledneKroki.add(krok);
        }
    }

    private String pominSlowoKluczowe(String tekst) {
        for (String slowo : SLOWA_KLUCZOWE) {
            if (zaczynaSieOd(tekst, slowo)) {
                String reszta = tekst.substring(slowo.length());
                if (reszta.startsWith(":")) {
                    reszta = reszta.substring(1);
                }
                return reszta.trim();
            }
        }
        return tekst;
    }

    private boolean zaczynaSieOd(String tekst, String poczatek) {
        if (!tekst.startsWith(poczatek)) {
            return false;
        }

        if (tekst.length() == poczatek.length()) {
            return true;
        }

        char znak = tekst.charAt(poczatek.length());
        return !Character.isLetterOrDigit(znak);
    }

    public List<Step> getInvalidSteps() {
        return bledneKroki;
    }
}
