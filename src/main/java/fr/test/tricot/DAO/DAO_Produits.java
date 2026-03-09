package fr.test.tricot.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fr.test.tricot.beans.Clients;
import fr.test.tricot.beans.Produits;
import fr.test.tricot.requests.Requests;

public class DAO_Produits implements Requests{
	private PreparedStatement ps= null;
	private Statement st = null;
	private ResultSet res = null;
	public List<Produits> selectAll(Connection cnx){
		 List<Produits> lc = new ArrayList<Produits>();
		 
		 try {
			 st = cnx.createStatement();
			 res = st.executeQuery(SELECT_PRODUITS);
			 while(res.next()) {
				 Produits p = new Produits(res.getInt("idproduit"),
						 res.getString("marque"),res.getString("type"),
						 res.getString("reference"),res.getString("designation"),
						 res.getString("composition"),res.getString("couleur"),
						 res.getDouble("poids"),res.getDouble("longueur"),
						 res.getString("groupe_fil"), res.getString("aiguilles"),
						 res.getString("crochet"),res.getString("lavage"), res.getInt("idImages"),res.getString("description"),
						 res.getDouble("prix"),res.getBoolean("disponible"),
						 res.getInt("consulte"),res.getInt("idAiguille"),
						 res.getInt("idCouleurs"),res.getInt("idmatieres"),
						 res.getInt("idTVA"),res.getInt("idRemises"));
				 lc.add(p);
				 p=null;
			}
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
		 return lc;
	}
	public Produits select(Connection cnx,int idproduit) {
		Produits p = null;
		try {
			ps = cnx.prepareStatement(SELECT_PRODUITS_FROM_ID);
			ps.setInt(1, idproduit);
			
			res = ps.executeQuery();
			while(res.next()) {
				p = new Produits(res.getInt("idproduit"),
						 res.getString("marque"),res.getString("type"),
						 res.getString("reference"),res.getString("designation"),
						 res.getString("composition"),res.getString("couleur"),
						 res.getDouble("poids"),res.getDouble("longueur"),
						 res.getString("groupe_fil"), res.getString("aiguilles"),
						 res.getString("crochet"),res.getString("lavage"), res.getInt("idImages"),res.getString("description"),
						 res.getDouble("prix"),res.getBoolean("disponible"),
						 res.getInt("consulte"),res.getInt("idAiguille"),
						 res.getInt("idCouleurs"),res.getInt("idmatieres"),
						 res.getInt("idTVA"),res.getInt("idRemises"));
				
				break;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return p;
	}
	public int insertInto(Connection cnx, Produits P) {
		int ex=-1;
		try {
			ps=cnx.prepareStatement(INSERT_NEW_PRODUITS);
			//nom,prenom,email,tel,datenaissance,datecreation
			
			ps.setString(1, P.getMarque());
			ps.setString(2, P.getType());
			ps.setString(3, P.getReference());
			ps.setString(4, P.getDesignation());
			ps.setString(5, P.getComposition());
			ps.setString(6, P.getColor());
			ps.setDouble(7, P.getPoids());
			ps.setDouble(8, P.getLongueur());
			ps.setString(9, P.getGroupe_fil());
			ps.setString(10, P.getAiguilles());
			ps.setString(11, P.getCrochet());
			ps.setString(12, P.getLavage());
			ps.setInt(13, P.getIdImages());
			ps.setString(14, P.getDescription());
			ps.setDouble(15, P.getPrix());
			ps.setBoolean(16, P.isDisponible());
			ps.setInt(17, P.getConsulte());
			ps.setInt(18, P.getIdAiguille());
			ps.setInt(19, P.getIdCouleurs());
			ps.setInt(20, P.getIdmatieres());
			ps.setInt(21, P.getIdTVA());
			ps.setInt(22, P.getIdRemises());
			
			
			ex = ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return ex;
	}
	public int update(Connection cnx, Produits P) {
		try {
			ps = cnx.prepareStatement(UPDATE_PRODUITS_FROM_IDPRODUIT);
			ps.setString(1, P.getMarque());
			ps.setString(2, P.getType());
			ps.setString(3, P.getReference());
			ps.setString(4, P.getDesignation());
			ps.setString(5, P.getComposition());
			ps.setString(6, P.getColor());
			ps.setDouble(7, P.getPoids());
			ps.setDouble(8, P.getLongueur());
			ps.setString(9, P.getGroupe_fil());
			ps.setString(10, P.getAiguilles());
			ps.setString(11, P.getCrochet());
			ps.setString(12, P.getLavage());
			ps.setInt(13, P.getIdImages());
			ps.setString(14, P.getDescription());
			ps.setDouble(15, P.getPrix());
			ps.setBoolean(16, P.isDisponible());
			ps.setInt(17, P.getConsulte());
			ps.setInt(18, P.getIdAiguille());
			ps.setInt(19, P.getIdCouleurs());
			ps.setInt(20, P.getIdmatieres());
			ps.setInt(21, P.getIdTVA());
			ps.setInt(22, P.getIdRemises());
			
			ps.setInt(23, P.getIdproduit());	
			return ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			return -1;
		}
	}
	public int update_supprimer(Connection cnx, int idproduits) {
		try {
			ps = cnx.prepareStatement(RETIRER_ARTCILE);
			
			
			ps.setInt(1, idproduits);	
			return ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			return -1;
		}
	}
	
}
