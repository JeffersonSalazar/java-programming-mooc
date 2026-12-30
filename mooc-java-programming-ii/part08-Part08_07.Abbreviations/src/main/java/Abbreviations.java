
import java.util.HashMap;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Jefferson
 */
public class Abbreviations {

    private HashMap<String, String> abbreviations;

    public Abbreviations() {
        this.abbreviations = new HashMap<>();
    }

    public void addAbbreviation(String abbrevation, String explanation) {
        if (!(this.abbreviations.containsKey(abbrevation))) {
            this.abbreviations.put(abbrevation, explanation);
        }
    }

    public boolean hasAbbreviation(String abbreviaiton) {
        if (this.abbreviations.containsKey(abbreviaiton)) {
            return true;
        }
        return false;
    }

    public String findExplanationFor(String abbreviation) {
        String explanation = this.abbreviations.get(abbreviation);
        return explanation;

    }
}
