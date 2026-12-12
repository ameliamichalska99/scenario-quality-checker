package pl.put.poznan.transformer.logic.visitor;
import pl.put.poznan.transformer.model.Scenario;
import pl.put.poznan.transformer.model.Step;

public class KeywordCountingVisitor implements ScenarioVisitor {
    private int licznik =0;

    @Override
    public void visit(Scenario scenariusz) { }

    @Override
    public void visit(Step krok) {
        if (krok ==null || krok.getText() ==null) {
            return;}

        String tekst = krok.getText().trim();
        if (startsWithKeyword(tekst, "IF") ||startsWithKeyword(tekst, "ELSE")|| startsWithKeyword(tekst, "FOR EACH")) {
            licznik++;}
    }

    public int getCount() {
        return licznik;}


    private boolean startsWithKeyword(String tekst, String slowo) {
        if (!tekst.startsWith(slowo)) {
            return false;
        }
        if (tekst.length() ==slowo.length()) {
            return true;    }
        char znak =tekst.charAt(slowo.length());
        return !Character.isLetterOrDigit(znak);
    }

}
