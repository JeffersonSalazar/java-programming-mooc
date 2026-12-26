
import java.util.ArrayList;


/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Jefferson
 */
public class Database {

    private ArrayList<Bird> database;

    public Database() {
        this.database = new ArrayList<>();
    }

    public void add(Bird newBird) {
        this.database.add(newBird);
    }

    public void printAll() {
        for (Bird list : this.database) {
            System.out.println(list);
        }
    }

    public void addObservation(String name) {
        for (Bird list : this.database) {
            if (list.getName().equals(name)) {
                list.addObservation();
                return;
            }
        }

        System.out.println("Not a bird!");
    }

    public void one(String bird) {
        for (Bird list : this.database) {
            if (list.getName().equals(bird)) {
                System.out.println(list);
                return;
            }
        }
        System.out.println("Not a bird!");
    }
}
