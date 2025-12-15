package exoSavane;

public class Lion {
    private String name;

    public Lion(String name) {
        this.name = name;
    }

    public String attack(Gazelle gazelle){
        return gazelle.beAttacked(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}