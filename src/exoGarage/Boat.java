package exoGarage;

public class Boat extends Vehicle implements ICarburant {

    public Boat(String color, int nbOfPassenger) {
        super(color, nbOfPassenger);
    }

    @Override
    public void honk() {
        System.out.println("Tuuuuuuuuuuuuu !");
    }

    @Override
    public void fillTank() {
        System.out.println("J'ai de plein de carburant");
    }

    @Override
    public void wash() {
        System.out.println("Je suis un bateau tout propre !");
    }
}
