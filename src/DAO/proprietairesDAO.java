package DAO;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import config.Connexion;
import model.proprietaires;
import java.sql.SQLException;
public class proprietairesDAO {
    public ArrayList<proprietaires> getproprietqires(){
        ArrayList <proprietaires> proprietaires =new ArrayList<>();
        String sql ="select id ,nom,prenom,adresse from proprietaire";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                int id = rs.getInt("id");
                String nom = rs.getNString("nom");
                String prenom = rs.getNString("prenom");
                String adresse = rs.getNString("adresse");
                proprietaires p = new proprietaires(id,nom,prenom,adresse);
                proprietaires.add(p);

            }

        }catch (SQLException  ex){
            System.out.println("Erreur: "+ex.getMessage());
        }
        return proprietaires;
    }
    public proprietaires rechercherproprietqires(int id ){

        String sql ="select id,nom,prenom,adresse from proprietaire  where id = ?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                String nom = rs.getNString("nom");
                String prenom = rs.getNString("prenom");
                String adresse = rs.getNString("adresse");
                proprietaires p = new proprietaires(id,nom,prenom,adresse);
                return  p;

            }

        }catch (SQLException  ex){
            System.out.println("Erreur: "+ex.getMessage());
        }
        return null;
    }
    public void ajouter(proprietaires p){
        String sql = "INSERT INTO proprietaire(nom,prenom,adresse) VALUES(?,?,?)";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1,p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdresse());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erreur: "+ex.getMessage());

        }
    }

    public void modifier(proprietaires p){
        String sql = "UPDATE proprietaire SET nom=?,prenom=?,adresse=? where id=?";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1,p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdresse());
            ps.setInt(4,p.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erreur: "+ex.getMessage());

        }
    }
    public void supprimer(proprietaires p){
        String sql = "DELETE from proprietaire where id=?";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setInt(1,p.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erreur: "+ex.getMessage());

        }
    }
}
