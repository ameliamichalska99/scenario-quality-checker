package pl.put.poznan.transformer.model;

import pl.put.poznan.transformer.logic.visitor.ScenarioElement;
import pl.put.poznan.transformer.logic.visitor.ScenarioVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Scenariusz z tytułem, aktorami i krokami.
 */
public class Scenario implements ScenarioElement{

    /** Tytuł scenariusza. */
    private String tytul;
    /** Lista aktorów. */
    private List<String> aktorzy = new ArrayList<>();
    /** Aktor systemowy. */
    private String aktorSystemowy;
    /** Lista kroków. */
    private List<Step> kroki = new ArrayList<>();

    /** Tworzy pusty scenariusz. */
    public Scenario(){}

    public String getTitle(){
        return tytul;
    }
    public void setTitle(String tytul){
        this.tytul = tytul;
    }
    public List<String> getActors(){
        return aktorzy;
    }
    public void setActors(List<String> aktorzy){
        if (aktorzy != null) {
            this.aktorzy = aktorzy;
        }
    }
    public String getSystemActor(){
        return aktorSystemowy;
    }
    public void setSystemActor(String aktorSystemowy){
        this.aktorSystemowy = aktorSystemowy;
    }
    public List<Step> getSteps(){
        return kroki;
    }
    public void setSteps(List<Step> kroki){
        if (kroki != null) {
            this.kroki = kroki;
        }
    }
    /**
     * Przekazuje scenariusz i kroki wizytatorowi.
     * @param wizytator wykonujący operacje
     */
    @Override
    public void accept(ScenarioVisitor wizytator) {
        wizytator.visit(this);
        for (Step krok :kroki) {
            krok.accept(wizytator);}
    }
}