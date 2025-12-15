package exoGarage;

public abstract class Vehicle implements ICleanable {
    protected String color;
    protected int nbOfPassenger;

    public Vehicle(String color, int nbOfPassenger){
        this.color = color;
        this.nbOfPassenger = nbOfPassenger;
    }

    abstract void honk();

    public void speed(){
        System.out.println("Mets la gomme bébé !");
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getNbOfPassenger() {
        return nbOfPassenger;
    }

    public void setNbOfPassenger(int nbOfPassenger) {
        this.nbOfPassenger = nbOfPassenger;
    }
}
