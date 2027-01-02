
import java.util.ArrayList;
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
public class VehicleRegistry {

    private HashMap<LicensePlate, String> vehicle;

    public VehicleRegistry() {
        this.vehicle = new HashMap<>();
    }

    public boolean add(LicensePlate licensePlate, String owner) {

        if (!this.vehicle.containsKey(licensePlate)) {
            this.vehicle.put(licensePlate, owner);
            return true;
        }
        return false;
    }

    public String get(LicensePlate licensePlate) {
        return this.vehicle.get(licensePlate);
    }

    public boolean remove(LicensePlate licensePlate) {
        if (this.vehicle.containsKey(licensePlate)) {
            this.vehicle.remove(licensePlate);
            return true;
        }
        return false;
    }

    public void printLicensePlates() {
        for (LicensePlate plate : this.vehicle.keySet()) {
            System.out.println(plate);
        }
    }

    public void printOwners() {
        ArrayList<String> printedOwners = new ArrayList<>();

        for (String owner : this.vehicle.values()) {
            if (!printedOwners.contains(owner)) {
                System.out.println(owner);
                printedOwners.add(owner);
            }
        }
    }
}
