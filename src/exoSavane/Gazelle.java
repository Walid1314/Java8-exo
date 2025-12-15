package exoSavane;

public class Gazelle {

    //public Gazelle(){}

    private String flee(Lion lion){
        return "Je t'ai bien eu "+lion.getName()+" !";
    }

    /*public void flee(String nameOfEnemy){
        System.out.println("Je t'ai bien eu "+nameOfEnemy+" !");
    }*/

    private String die(){
        return "Adieu monde cruel !";
    }

    public String beAttacked(Lion enemy){
        /*if(Math.random() <= 0.5)
            return flee(enemy);
        //else
        return die();*/

        return Math.random() <= 0.5 ? flee(enemy)
                : die();
    }
}
