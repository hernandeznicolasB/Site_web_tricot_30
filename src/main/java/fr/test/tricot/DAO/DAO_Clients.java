package fr.test.tricot.DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fr.test.tricot.requests.Requests;
import fr.test.tricot.beans.Clients;
import fr.test.tricot.beans.Comptes;

public class DAO_Clients implements Requests{
	private PreparedStatement ps= null;
	private Statement st = null;
	private ResultSet res = null;
	
	public List<Clients> selectAll(Connection cnx){
		 List<Clients> lc = new ArrayList<Clients>();
		 
		 try {
			 st = cnx.createStatement();
			 res = st.executeQuery(SELECT_CLIENTS);
			 while(res.next()) {
				 Clients c = new Clients(res.getInt("idClient"),
				 		res.getString("nom"), res.getString("prenom"),
				 		res.getString("email"), res.getString("tel"),
				 		res.getDate("datenaissance"), res.getDate("datecreation"),
				 		res.getDate("datemodification"));
				 lc.add(c);
				 c=null;
			}
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
		 return lc;
	}
	public int update_mot_de_passe(Connection cnx, String pseudo, String email, String mdp) {
		try {
			ps = cnx.prepareStatement(UPDATE_MOT_DE_PASSE);
			
			ps.setString(1, mdp);
			ps.setString(2, pseudo);
			ps.setString(3, email);
			
			
			return ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			return -1;
		}
	}
	public int update(Connection cnx, Clients c, String old_email) {
		try {
			ps = cnx.prepareStatement(UPDATE_CLIENT_FROM_EMAIL);
			
			ps.setString(1, c.getPrenom());
			ps.setString(2, c.getNom());
			ps.setString(3, c.getEmail());
			ps.setString(4, c.getTel());
			ps.setDate(5, c.getDatenaissance());
			ps.setDate(6, c.getDatemodification());
			ps.setString(7, old_email);
			
			return ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			return -1;
		}
	}
	public boolean existsEmail(Connection cnx, String email) {
		boolean exist = false;
		try {
			ps = cnx.prepareStatement(EXISTS_EMAIL);
			ps.setString(1, email);
			res = ps.executeQuery();
			
			while(res.next()) {
				String valemail = res.getString("email");
				if(valemail!=null)
					exist = true;
				break;
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return exist;
	}
	public boolean existsPseudo(Connection cnx, String pseudo) {
		boolean exist = false;
		try {
			ps = cnx.prepareStatement(EXISTS_PSEUDO);
			ps.setString(1, pseudo);
			res = ps.executeQuery();
			
			while(res.next()) {
				String valpseudo = res.getString("pseudo");
				if(valpseudo!=null)
					exist = true;
				break;
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return exist;
	}
	public Clients select(Connection cnx,int idClient) {
		Clients c = null;
		try {
			ps = cnx.prepareStatement(SELECT_FROM_IDCLIENT);
			ps.setInt(1, idClient);
			
			res = ps.executeQuery();
			while(res.next()) {
				c = new Clients(
						res.getString("nom"), res.getString("prenom"),
						res.getString("email"), res.getString("tel"),
						res.getDate("datenaissance"),res.getDate("datecreation"), true
						);
				
				break;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return c;
	}
	public Clients select(Connection cnx,String email) {
		Clients c = null;
		try {
			ps = cnx.prepareStatement(SELECT_FROM_EMAIL);
			ps.setString(1, email);
			
			res = ps.executeQuery();
			while(res.next()) {
				//idclient,nom,prenom,email,tel,datenaissance,datecreation,datemodification 
				
				//Clients(int idclient, String nom, String prenom, String email, String tel, Date datenaissance, Date datecreation, 
				//Date datemodification)
				c = new Clients(
						res.getInt("idclient"),
						res.getString("nom"), res.getString("prenom"),
						res.getString("email"), res.getString("tel"),
						res.getDate("datenaissance"),res.getDate("datecreation"),res.getDate("datemodification")
						);
				
				break;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return c;
	}
	public Comptes selectCpt(Connection cnx,String pseudo, String psw) {
		Comptes comptes = null;
		try {
			ps = cnx.prepareStatement(SELECT_COMPTE);
			ps.setString(1, pseudo);
			ps.setString(2, psw);
			res=ps.executeQuery();
			while(res.next()) {
				comptes = new Comptes(res.getInt("idclient"),res.getString("pseudo"),res.getString("psw"));
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return comptes;
	}
	public Clients select_tempo(Connection cnx,String email) {
		Clients c = null;
		try {
			ps = cnx.prepareStatement(SELECT_TEMPO_FROM_EMAIL);
			ps.setString(1, email);
			
			res = ps.executeQuery();
			while(res.next()) {
				c = new Clients(
						res.getString("nom"), res.getString("prenom"),
						res.getString("email"), res.getString("tel"),
						res.getDate("datenaissance"),res.getDate("datecreation"), true
						);
				
				break;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return c;
	}
	
	public int insertInto(Connection cnx, Clients c) {
		int ex=-1;
		try {
			ps=cnx.prepareStatement(INSERT_NEW_CLIENTS);
			//nom,prenom,email,tel,datenaissance,datecreation
			ps.setString(1, c.getNom());
			ps.setString(2, c.getPrenom());
			ps.setString(3, c.getEmail());
			ps.setString(4, c.getTel());
			ps.setDate(5, c.getDatenaissance());
			ps.setDate(6, c.getDatecreation());
			
			ex = ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return ex;
	}
	public boolean existsCpt(Connection cnx,String pseudo) {
		boolean exist = false;
		try {
			ps = cnx.prepareStatement(EXISTS_COMPTE_FROM_PSEUDO);
			ps.setString(1, pseudo);
			res = ps.executeQuery();
			
			while(res.next()) {
				String valemail = res.getString("pseudo");
				if(valemail!=null)
					exist = true;
				break;
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return exist;
	}
	public int insertIntoCpt(Connection cnx, Comptes c) {
		int ex=-1;
		try {
			//idclient,pseudo,psw,datecreation,actif,permanent,`role`,datemodification
			ps=cnx.prepareStatement(INSERT_NEW_COMPTES);
			ps.setInt(1, c.getIdClient());
			ps.setString(2, c.getPseudo());
			ps.setString(3, c.getPsw());
			ps.setDate(4, c.getDatecreation());
			ps.setBoolean(5, true);
			ps.setBoolean(6, true);
			ps.setBoolean(7, true);
			ps.setDate(8, null);
			ex = ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return ex;
	}
	public int getNBClients_2(Connection cnx) {
		int nb= -1;
		try {
			st = cnx.createStatement();
			res = st.executeQuery(NB_CLIENTS_INSCRIT);
			while(res.next()) {
				nb = res.getInt(1);
				break;
			}
			return nb;
		}catch(SQLException e) {
			e.printStackTrace();
			return nb;
		}
	}
	public void createCopyClients(Connection cnx) {
		try {
			st = cnx.createStatement();
			st.execute("DROP TABLE IF EXISTS tempo_clients;");
			st.execute("CREATE TABLE tempo_clients AS SELECT * FROM CLIENTS WHERE 1;");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public String deleteClient(Connection cnx, String email) {
		this.createCopyClients(cnx);
		int ex=-1;
		try {
			ps=cnx.prepareStatement(DELETE_CLIENT_FROM_EMAIL);
			ps.setString(1, email);
			ex = ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return email;
	}
	
	public void Cancel_delete(Connection cnx,String email){
		
		Clients c= select_tempo(cnx,email);
			
				insertInto(cnx, c);	
		
	}
	
}
