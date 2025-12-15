package exoGarage;

import java.util.ArrayList;

public class Garage {
    private ArrayList<Vehicle> vehicles;

    public Garage(){
        vehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle newVehicle) {
        vehicles.add(newVehicle);
    }

    public void washAllVehicles(){
        for(Vehicle vehicle : vehicles){
            vehicle.wash();

            /*Car c1 = (Car)vehicle;
            c1.openTrunk();*/

            if( vehicle instanceof Car )
                ((Car)vehicle).openTrunk();

        }

        /*for (int i = 0; i < vehicles.size(); i++) {
            vehicles.get(i).wash();
        }*/
    }

}
