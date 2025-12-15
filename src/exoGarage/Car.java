package exoGarage;

public class Car extends Vehicle implements ICarburant {
    private String brand;

    // pour illustration
    public Car(String color, String brand) {
        super(color, 4);
        this.brand = brand;
    }

    public Car(String color, int nbOfPassenger, String brand) {
        super(color, nbOfPassenger);
        this.brand = brand;
    }

    public void openTrunk() {
        System.out.println("Mon coffre est ouvert !");
    }

    @Override
    public void honk() { // provient de la mère
        System.out.println("Tutut");
    }

    @Override
    public void wash() { // provient de la mère via ICleanable
        System.out.println("Je suis une voiture toute propre !");
    }

    @Override
    public String toString() { // provient de la superclasse Object
        return "Je suis une voiture de marque " +
                brand + ", de couleur" + color +
                " et de " + nbOfPassenger + " places";
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public void fillTank() {
        System.out.println("J'ai de plein de carburant");
    }
}
