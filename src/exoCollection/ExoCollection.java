package exoCollection;

import java.util.*;

public class ExoCollection {
    private List<String> countries;
    private List<Pays> paysList;
    private Map<String, Integer> countryMap;
    private String output;

    /*public ExoCollection(){
        countries = new ArrayList<>();
        paysList = new ArrayList<>();
    }*/

    public void countryListExo() {
        countries = new ArrayList<>();

        //1 : les ajouts
        /*countries.add("France");
        countries.add("Espagne");
        countries.add("Maroc");
        countries.add("Chine");
        countries.add("Inde");
        countries.add("Russie");
        countries.add("Mexique");*/

        //String[] array = {"France","Espagne","Maroc","Chine","Inde","Russie","Mexique"};
        countries.addAll(Arrays.asList("France","Espagne","Maroc","Chine","Inde","Russie","Mexique"));

        //2 et 3
        printCountries(true);

        //4 : supprimer Chine
        //countries.remove("Chine");
        countries.remove(countries.indexOf("Chine"));
        printCountries(true);

        //5 : remplacer Russie -> Ukraine
        countries.set(countries.indexOf("Russie"), "Ukraine");
        printCountries(false);

        //6 : Ajouter Argentine apres Maroc
        countries.add(countries.indexOf("Maroc")+1,"Argentine");
        printCountries(true);

        //7 : supprimer les pays
        countries.clear();
        printCountries(true);
    }

    public void paysListExo() {
        paysList = new ArrayList<>();

        Pays france = new Pays("France"); // a => #3 => #45 ("France")
        Pays espagne = new Pays("Espagne"); // espagne => #9 => #98 ("Espagne")
        Pays maroc = new Pays("Maroc");
        Pays chine = new Pays("Chine");
        Pays inde = new Pays("Inde");
        Pays russie = new Pays("Russie");
        Pays mexique = new Pays("Mexique");

        paysList.add(france);
        //paysList.add(new Pays("France"));
        paysList.add(espagne);
        paysList.add(maroc);
        paysList.add(chine);
        paysList.add(inde);
        paysList.add(russie);
        paysList.add(mexique);

        printPaysList(true);

        //4 : supprimer Chine
        paysList.remove(chine);
        //paysList.remove(paysList.indexOf("Chine"));
        printPaysList(true);

        //5 : remplacer Russie -> Ukraine
        paysList.set(paysList.indexOf(russie), new Pays("Ukraine"));
        printPaysList(false);

        //6 : Ajouter Argentine apres Maroc
        paysList.add(paysList.indexOf(maroc)+1, new Pays("Argentine"));
        printPaysList(true);

        //7 : supprimer les pays
        paysList.clear();
        printPaysList(true);
    }

    public void countryPopulationExo() {
        countryMap = new HashMap<>();
        output = null;

        //1
        countryMap.put("France",68_000_000);
        countryMap.put("Mexique",126_700_000);
        countryMap.put("Laos",7_700_000);

        //2
        printCountryPopulationInfos();

        //3 : pays < 10 millions d'hab ?
        for (Map.Entry<String, Integer> entry : countryMap.entrySet())
            if(entry.getValue() < 10_000_000)
                output = "\nLe pays ayant moins de 10 million d'habitants est le "+entry.getKey();
        System.out.println(output);

        //4 : ajout Australie avec France
        countryMap.put("Australie",26_500_000);
        printCountryPopulationInfos();

        //5 : nom de pays par population croissante
        List<Integer> populationList = new ArrayList<>(countryMap.values());
        Collections.sort(populationList);
        output = "\nVoici la liste des pays triés par nombre de population croissant :";
        for(Integer population : populationList){
            for (Map.Entry<String, Integer> entry : countryMap.entrySet()) {
                if(entry.getValue().equals(population)) {
                    output += "\n" + entry.getKey();
                    break;
                }
            }
        }
        System.out.println(output);

        //6 : liste des pays -> pop par ordre alphabétique
        output = "\nVoici les infos triées par nom de pays (ordre alphabetique) :";
        new ArrayList<>(countryMap.keySet()).stream().sorted().forEach(pays -> { // version pro
                    for (Map.Entry<String, Integer> entry : countryMap.entrySet())
                        if (entry.getKey().equals(pays))
                            output += "\n" + pays + " -> "+ entry.getValue();
                }
        );
        System.out.println(output);
    }

    private void printCountries(boolean isToPrintSize) {
        String output = "";
        for (String country : countries) {
            output += country+", ";
        }

        if(isToPrintSize)
            output += "\nIl y a dans cette collection "+countries.size()+" pays.";

        System.out.println(output);
    }

    private void printPaysList(boolean isToPrintSize) {
        String output = "";
        for (Pays pays : paysList) {
            output += pays.getNom()+", ";
        }

        if(isToPrintSize)
            output += "\nIl y a dans cette collection "+paysList.size()+" pays.";

        System.out.println(output);
    }

    private void printCountryPopulationInfos() {
        output = "\nVoici les infos :";
        for (Map.Entry<String, Integer> entry : countryMap.entrySet())
            output += "\n" + entry.getKey() + " -> "+ entry.getValue();
        System.out.println(output);
    }
}
