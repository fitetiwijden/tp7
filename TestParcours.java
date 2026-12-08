
package packagee;

public class TestParcours {

    public static void main(String[] args) {

        String ville = "Mahdia";
        String activite = "Visite guidée";
        String texte = "Java et la POO";

        Parcours p1 = new Parcours("Visite historique", "Mahdia", 3);
        Parcours p2 = new Parcours("Découverte de la ville", "Monastir", 2);

        ParcoursGuide p3 = new ParcoursGuide("Visite guidée", "Sousse", 4, "Sami");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        p1.setDuree(5);

        System.out.println("Après modification :");
        System.out.println(p1);

        System.out.println("Manipulation des chaînes de caractères String");

        System.out.println(ville.length());
        System.out.println(ville.charAt(0));
        System.out.println(ville.substring(0, 3));
        System.out.println(ville + " " + activite);
        System.out.println(ville.equals("Mahdia"));

        int nombre = 25;
        String chaine = String.valueOf(nombre);
        System.out.println(chaine);

        String nmbre = "123";
        int valeur = Integer.parseInt(nmbre);
        System.out.println(valeur);

        System.out.println(ville.toUpperCase());

        String ville2 = ville;
        System.out.println(ville2);
    }
}
