package exoGarage;

public class Bike extends Vehicle {

    public Bike(String color, int nbOfPassenger) {
        super(color, nbOfPassenger);
    }

    @Override
    public void honk() {
        System.out.println("Dring dring !");
    }

    @Override
    public void wash() {
        System.out.println("Je suis un vélo tout propre !");
    }
}