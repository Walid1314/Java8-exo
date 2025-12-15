package exoSavane;

public class Savana {

    public void lionAttacksGazelle(
            Lion lion, Gazelle gazelle
    ){

        String history = "Le lion "+lion.getName()+" se balade dans la savane et "
                + "voit une gazelle bien juteuse.\n"
                + lion.getName()+" attaque la gazelle."
                + lion.attack(gazelle);
        // ou
        String history2 = "Le lion "+lion.getName()+" se balade dans la savane et voit une gazelle bien juteuse.";
        history2 += lion.getName()+" attaque la gazelle.\n";
        history2 += lion.attack(gazelle);
        // ou plus pro
        StringBuilder sb = new StringBuilder();
        sb.append("Le lion ")
                .append(lion.getName())
                .append(" se balade dans la savane et ")
                .append("voit une gazelle bien juteuse.\n")
                .append(lion.getName())
                .append(" attaque la gazelle.\n")
                .append(lion.attack(gazelle));
        String history3 = sb.toString();

        System.out.println(history);
        System.out.println(history2);
        System.out.println(history3);
    }
}
