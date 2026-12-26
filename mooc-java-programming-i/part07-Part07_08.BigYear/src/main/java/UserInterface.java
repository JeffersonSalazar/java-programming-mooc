
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Jefferson
 */
public class UserInterface {

    private Scanner scanner;
    private Database database;

    public UserInterface(Scanner scanner, Database database) {
        this.scanner = scanner;
        this.database = database;
    }

    public void start() {
        while (true) {
            System.out.println("? ");
            String command = scanner.nextLine();
            if (command.equals("Add")) {
                add();
            } else if (command.equals("Observation")) {
                observation();
            } else if (command.equals("All")) {
                all();
            } else if (command.equals("One")) {
                one();
            } else if (command.equals("Quit")) {
                break;
            }
        }
    }

    public void add() {
        System.out.println("Name: ");
        String name = scanner.nextLine();
        System.out.println("Name in Latin: ");
        String nameInLatin = scanner.nextLine();

        Bird newBird = new Bird(name, nameInLatin);
        this.database.add(newBird);
    }

    public void observation() {
        System.out.println("Bird? ");
        String bird = scanner.nextLine();
        this.database.addObservation(bird);
    }

    public void all() {
        this.database.printAll();
    }

    public void one() {
        System.out.println("Bird? ");
        String bird = scanner.nextLine();
        this.database.one(bird);
    }
}
