package exoGarage;

public class Moto extends Vehicle implements ICarburant {

    public Moto(String color, int nbOfPassenger) {
        super(color, nbOfPassenger);
    }

    @Override
    public void honk() {
        System.out.println("Bip bip !");
    }

    @Override
    public void fillTank() {
        System.out.println("J'ai de plein de carburant");
    }

    @Override
    public void wash() { // provient de la mère via ICleanable
        System.out.println("Je suis une moto toute propre !");
    }
}
