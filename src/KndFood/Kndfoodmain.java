package KndFood;
import java.util.Scanner;


public class Kndfoodmain {
    public static void main(String[] args) throws InvalidArticleException{
        Scanner scanner = new Scanner(System.in);

        // Initialisation du catalogue
        Catalogue catalogue = new Catalogue();
        catalogue.ajouterArticle(new Article("KIT_BOL1", "Bol végétarien", 5990, 12));
        catalogue.ajouterArticle(new Article("TOMATE3", "Tomates x3", 990, 40));

        // Codes promo disponibles
        CodePromo[] codes = {
            new CodePromo("KENDI10", 10),
            new CodePromo("KENDI25", 25)
        };

        // Création du panier
        Panier panier = new Panier();

        System.out.println("=== Bienvenue chez KendiFood ===");

        while (true) {
            System.out.println("\n--- Catalogue ---");
            catalogue.afficherCatalogue();

            System.out.print("\nEntrez l'ID de l'article à ajouter (ou 'fin' pour terminer) : ");
            String id = scanner.nextLine();
            if (id.equalsIgnoreCase("fin")) break;

            System.out.print("Quantité : ");
            String saisieQte = scanner.nextLine().trim(); // lire en tant que chaîne
            try {
                int quantite = Integer.parseInt(saisieQte); // convertir en entier
                panier.ajouterAuPanier(catalogue, id, quantite);
                System.out.println("✅ Article ajouté au panier !");
            } catch (NumberFormatException e) {
                System.out.println("❌ Quantité invalide (non numérique). Réessayez.");
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Erreur : " + e.getMessage());
            }
        }

        // Affichage du panier
        System.out.println("\n--- Votre panier ---");
        panier.afficherPanier();

        // Application du code promo
        System.out.print("\nEntrez un code promo (ou laissez vide) : ");
        String code = scanner.nextLine().trim();

        // Génération du reçu
        String recu = panier.genererRecu(code, codes);
        System.out.println("\n" + recu);

        System.out.println("🧾 Merci pour votre commande !");
        scanner.close();
    }
}
