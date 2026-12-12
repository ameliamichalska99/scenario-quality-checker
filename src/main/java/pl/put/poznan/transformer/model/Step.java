package pl.put.poznan.transformer.model;

import pl.put.poznan.transformer.logic.visitor.ScenarioElement;
import pl.put.poznan.transformer.logic.visitor.ScenarioVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Reprezentuje pojedynczy krok scenariusza.
 * Krok zawiera tekst oraz listę podkroków.
 * Dzięki podkrokom możliwe jest tworzenie zagnieżdżonych
 * struktur scenariusza.
 */
public class Step implements ScenarioElement{
    /** Tekst kroku. */
    private String tekst;

    /** Lista podkroków należących do kroku. */
    private List<Step> podkroki = new ArrayList<>();

    /**
     * Tworzy pusty krok scenariusza.
     */
    public Step(){}

    /**
     * Zwraca tekst kroku.
     * @return tekst kroku
     */
    public String getText(){
        return tekst;
    }

    /**
     * Ustawia tekst kroku.
     * @param tekst nowy tekst kroku
     */
    public void setText(String tekst){
        this.tekst = tekst;
    }

    /**
     * Zwraca listę podkroków.
     * @return lista podkroków
     */
    public List<Step> getSubSteps(){
        return podkroki;
    }

    /**
     * Ustawia listę podkroków.
     * @param podkroki nowa lista podkroków
     */
    public void setSubSteps(List<Step> podkroki){
        this.podkroki = podkroki;
    }

    /**
     * Przekazuje krok wizytatorowi, a następnie przechodzi
     * przez wszystkie jego podkroki.
     * @param wizytator wizytator wykonujący operację na kroku
     */
    @Override
    public void accept(ScenarioVisitor wizytator) {
        wizytator.visit(this);
        for (Step podkrok : podkroki) {
            podkrok.accept(wizytator);}
    }
}