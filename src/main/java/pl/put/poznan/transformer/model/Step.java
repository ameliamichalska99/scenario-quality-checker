package pl.put.poznan.transformer.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Jeden krok scenariusza.
 */
public class Step{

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
        this.podkroki = podkroki;
    }
}