import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.compte;
import config.Connexion;
public class CompteDAO {

    // 1. AJOUTER UN COMPTE (CREATE)
    public void ajouter(compte c) {

        String sql = "INSERT INTO compte "
                + "(numero, solde, proprietaire_id) "
                + "VALUES (?, ?, ?)";

        try (Connection con = Connexion.ouvrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNumero());
            ps.setDouble(2, c.getSolde());
            ps.setInt(3, c.getId_proprietaires());

            ps.executeUpdate();

            System.out.println("Compte ajouté avec succès !");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. LISTER TOUS LES COMPTES (READ)
    public List<compte> listerTous() {

        List<compte> comptes = new ArrayList<>();

        String sql = "SELECT * FROM compte";

        try (Connection con = Connexion.ouvrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                compte c = new compte(
                        rs.getString("numero"),
                        rs.getDouble("solde"),
                        rs.getInt("proprietaire_id")
                );

                comptes.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return comptes;
    }

    // 3. CHERCHER UN COMPTE PAR NUMERO
    public compte chercherParNumero(String numero) {

        String sql = "SELECT * FROM compte WHERE numero = ?";

        try (Connection con = Connexion.ouvrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new compte(
                            rs.getString("numero"),
                            rs.getDouble("solde"),
                            rs.getInt("proprietaire_id")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 4. MODIFIER LE SOLDE (UPDATE)
    public void modifierSolde(String numero, double nouveauSolde) {

        String sql = "UPDATE compte SET solde = ? WHERE numero = ?";

        try (Connection con = Connexion.ouvrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, nouveauSolde);
            ps.setString(2, numero);

            ps.executeUpdate();

            System.out.println("Solde modifié avec succès !");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. SUPPRIMER UN COMPTE (DELETE)
    public void supprimer(String numero) {

        String sql = "DELETE FROM compte WHERE numero = ?";

        try (Connection con = Connexion.ouvrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);

            ps.executeUpdate();

            System.out.println("Compte supprimé avec succès !");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6. BONUS : LISTER LES COMPTES D'UN PROPRIETAIRE
    public List<compte> listerParProprietaire(int proprietaireId) {

        List<compte> comptes = new ArrayList<>();

        String sql = "SELECT * FROM compte WHERE proprietaire_id = ?";

        try (Connection con = Connexion.ouvrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, proprietaireId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    compte c = new compte(
                            rs.getString("numero"),
                            rs.getDouble("solde"),
                            rs.getInt("proprietaire_id")
                    );

                    comptes.add(c);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return comptes;
    }
}