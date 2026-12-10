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
            if (aktor != null && !aktor.isEmpty() && tekst.startsWith(aktor)) {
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

    public List<Step> getInvalidSteps() {
        return bledneKroki;
    }
}
