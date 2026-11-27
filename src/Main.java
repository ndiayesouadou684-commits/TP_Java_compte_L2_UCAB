import java.util.List;
import DAO.CompteDAO;
import model.compte;
public class Main {

    public static void main(String[] args) {

        CompteDAO dao = new CompteDAO();

        // Identifiant d'un propriétaire déjà créé
        // Remplacer 1 par le véritable identifiant.
        int proprietaireId = 1;

        // 1. Ajouter deux comptes
        compte c1 = new compte("C005", 100000, proprietaireId);
        compte c2 = new compte("C006", 200000, proprietaireId);


        try {
            dao.ajouter(c1);
            dao.ajouter(c2);
        }catch (Exception e){
            System.out.println("Comptes deja existants,on continue...");
        }

        // 2. Lister tous les comptes
        System.out.println("\n=== LISTE DES COMPTES ===");

        List<compte> comptes = dao.listerTous();

        for (compte c : comptes) {
            System.out.println(
                    c.getNumero() + " | " +
                            c.getSolde() + " | " +
                            c.getProprietaires_id()
            );
        }

        // 3. Chercher un compte
        System.out.println("\n=== RECHERCHE ===");

        compte recherche = dao.chercherParNumero("C001");

        if (recherche != null) {
            System.out.println("Compte trouvé : "
                    + recherche.getNumero());
            System.out.println("Solde : "
                    + recherche.getSolde());
        } else {
            System.out.println("Compte introuvable !");
        }

        // 4. Modifier le solde
        System.out.println("\n=== MODIFICATION ===");

        dao.modifierSolde("C001", 150000);

        // Vérifier la persistance
        compte modifie = dao.chercherParNumero("C001");

        if (modifie != null) {
            System.out.println("Nouveau solde : "
                    + modifie.getSolde());
        }

        // 5. Supprimer un compte
        System.out.println("\n=== SUPPRESSION ===");

        dao.supprimer("C002");

        // 6. Bonus : comptes d'un propriétaire
        System.out.println("\n=== COMPTES DU PROPRIETAIRE ===");

        List<compte> liste =
                dao.listerParProprietaire(proprietaireId);

        for (compte c : liste) {
            System.out.println(
                    c.getNumero() + " | " + c.getSolde()
            );
        }
    }
}