package pl.put.poznan.transformer.model;

import pl.put.poznan.transformer.logic.visitor.ScenarioElement;
import pl.put.poznan.transformer.logic.visitor.ScenarioVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Jeden krok scenariusza.
 */
public class Step implements ScenarioElement{

    /** Tekst kroku. */
    private String tekst;
    /** Lista podkroków. */
    private List<Step> podkroki = new ArrayList<>();
    /** Tworzy pusty krok. */
    public Step(){}

    public String getText(){
        return tekst;
    }
    public void setText(String tekst){
        this.tekst = tekst;
    }

    public List<Step> getSubSteps(){
        return podkroki;
    }
    public void setSubSteps(List<Step> podkroki){
        if (podkroki != null) {
            this.podkroki = podkroki;
        }
    }

    /**
     * Przekazuje krok i podkroki wizytatorowi.
     * @param wizytator wykonujący operację
     */
    @Override
    public void accept(ScenarioVisitor wizytator) {
        wizytator.visit(this);
        for (Step podkrok : podkroki) {
            podkrok.accept(wizytator);}
    }
}