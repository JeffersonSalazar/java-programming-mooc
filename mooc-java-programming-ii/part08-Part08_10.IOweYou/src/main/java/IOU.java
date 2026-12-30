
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
public class IOU {

    private HashMap<String, Double> hashmap;

    public IOU() {
        this.hashmap = new HashMap<>();
    }

    public void setSum(String toWhom, double amount) {
        this.hashmap.put(toWhom, amount);
    }

    public double howMuchDoIOweTo(String toWhom) {
        if (this.hashmap.containsKey(toWhom)) {
            double howMuchDoIOweTo = this.hashmap.get(toWhom);
            return howMuchDoIOweTo;
        }
        
        return 0;
    }

}
