package pl.put.poznan.transformer.logic.visitor;
import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

import java.util.List;

public class NumberedScenarioVisitor implements ScenarioVisitor {

    private String wynik ="";

    @Override
    public void visit(Scenario scenariusz) {
        wynik ="";
        if (scenariusz ==null) {
            return;}
        if (scenariusz.getTitle() != null && !scenariusz.getTitle().isEmpty()) {
            wynik =wynik +"Tytuł: " +scenariusz.getTitle() +"\n"; }
        if (scenariusz.getActors() != null && !scenariusz.getActors().isEmpty()) {
            wynik =wynik+ "Aktorzy: " +String.join(", ", scenariusz.getActors()) +"\n"; }
        if (scenariusz.getSystemActor() != null && !scenariusz.getSystemActor().isEmpty()) {
            wynik =wynik +"Aktor systemowy: " +scenariusz.getSystemActor()+"\n"; }

        numberSteps(scenariusz.getSteps(), "", 0);
    }

    @Override
    public void visit(Step krok) {}

    private void numberSteps(List<Step> kroki, String prefiks, int poziom) {
        if (kroki == null) {
            return;}
        int numer = 1;
        for (Step krok :kroki) {
            if (krok ==null) {
                continue;}
            String numerKroku = prefiks +numer +".";
            String tekst = "";
            if (krok.getText() != null) {
                tekst = krok.getText().trim();}
            for (int i =0; i < poziom; i++) {
                wynik = wynik +"  ";
            }
            wynik = wynik +numerKroku + " " +tekst +"\n";
            numberSteps(krok.getSubSteps(), numerKroku, poziom + 1);
            numer++;
        }
    }

    public String getNumberedScenario() {
        return wynik.trim();
    }
}