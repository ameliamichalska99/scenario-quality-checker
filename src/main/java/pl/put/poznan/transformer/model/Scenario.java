package pl.put.poznan.transformer.model;

import pl.put.poznan.transformer.logic.visitor.ScenarioElement;
import pl.put.poznan.transformer.logic.visitor.ScenarioVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Reprezentuje scenariusz analizowany przez aplikację.
 * Scenariusz zawiera tytuł, listę aktorów, aktora systemowego
 * oraz listę kroków.
 * Może zostać odwiedzony przez wizytatora dzięki implementacji
 * interfejsu ScenarioElement.
 */
public class Scenario implements ScenarioElement{
    /** Tytuł scenariusza. */
    private String tytul;

    /** Lista aktorów występujących w scenariuszu. */
    private List<String> aktorzy = new ArrayList<>();

    /** Aktor systemowy scenariusza. */
    private String aktorSystemowy;

    /** Lista głównych kroków scenariusza. */
    private List<Step> kroki = new ArrayList<>();

    /**
     * Tworzy pusty scenariusz.
     */
    public Scenario(){}

    /**
     * Zwraca tytuł scenariusza.
     * @return tytuł scenariusza
     */
    public String getTitle(){
        return tytul;
    }

    /**
     * Ustawia tytuł scenariusza.
     * @param tytul nowy tytuł scenariusza
     */
    public void setTitle(String tytul){
        this.tytul = tytul;
    }

    /**
     * Zwraca listę aktorów występujących w scenariuszu.
     * @return lista aktorów
     */
    public List<String> getActors(){
        return aktorzy;
    }

    /**
     * Ustawia listę aktorów występujących w scenariuszu.
     * @param aktorzy nowa lista aktorów
     */
    public void setActors(List<String> aktorzy){
        this.aktorzy = aktorzy;
    }

    /**
     * Zwraca aktora systemowego scenariusza.
     * @return aktor systemowy
     */
    public String getSystemActor(){
        return aktorSystemowy;
    }

    /**
     * Ustawia aktora systemowego scenariusza.
     * @param aktorSystemowy nowy aktor systemowy
     */
    public void setSystemActor(String aktorSystemowy){
        this.aktorSystemowy = aktorSystemowy;
    }

    /**
     * Zwraca listę głównych kroków scenariusza.
     * @return lista kroków scenariusza
     */
    public List<Step> getSteps(){
        return kroki;
    }

    /**
     * Ustawia listę głównych kroków scenariusza.
     * @param kroki nowa lista kroków scenariusza
     */
    public void setSteps(List<Step> kroki){
        this.kroki = kroki;}

    /**
     * Przekazuje scenariusz wizytatorowi, a następnie przechodzi
     * przez wszystkie jego kroki.
     * @param wizytator wizytator wykonujący operację na scenariuszu
     */
    @Override
    public void accept(ScenarioVisitor wizytator) {
        wizytator.visit(this);
        for (Step krok :kroki) {
            krok.accept(wizytator);}       
    }
}