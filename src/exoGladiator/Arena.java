package exoGladiator;

public class Arena {

    public void deathFight(Gladiator g1, Gladiator g2) {
        StringBuilder sb = new StringBuilder();
        sb.append("Bienvenue au combat à mort de ")
                .append(g1.getName())
                .append(" et de ")
                .append(g2.getName())
                .append("\n");

        while(g1.isAlive() && g2.isAlive()) {
            g1.attack(g2);
            sb.append(g1.getName()+" attaque "+g2.getName()+"\n");
            sb.append(g2.toString()+"\n");
            if(g2.isAlive()) {
                g2.attack(g1);
                sb.append(g2.getName()+" attaque "+g1.getName()+"\n");
                sb.append(g1+"\n");
            }
            else
                sb.append(g2.getName()+" est mort !\n");
        }

        String nameOfWinner = g1.isAlive() ? g1.getName()
                : g2.getName();
        sb.append("La foule acclame notre vainqueur "+nameOfWinner+" !!");
        System.out.println(sb);
    }


}