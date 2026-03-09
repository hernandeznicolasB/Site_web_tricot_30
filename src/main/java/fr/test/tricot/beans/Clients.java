package fr.test.tricot.beans;

import java.sql.Date;
import java.util.Objects;

public class Clients {
	private int idclient;
	private String nom;
	private String prenom;
	private String email;
	private String tel;
	private Date datenaissance;
	private Date datecreation;
	private Date datemodification; 
	
	public Clients() {
		super();
	}
	
	public Clients(int idclient, String nom, String prenom, String email, String tel, Date datenaissance, Date datecreation, 
			Date datemodification) {
		super();
		this.idclient = idclient;
		this.nom = nom;
		this.prenom = prenom;
		this.email = email;
		this.tel = tel;
		this.datenaissance = datenaissance;
		this.datecreation = datecreation;
		this.datemodification = datemodification;
	}
	public Clients(String nom, String prenom, String email, String tel, Date datenaissance, Date datecreation, 
			Date datemodification) {
		super();
		this.nom = nom;
		this.prenom = prenom;
		this.email = email;
		this.tel = tel;
		this.datenaissance = datenaissance;
		this.datecreation = datecreation;
		this.datemodification = datemodification;
	}
	
	public Clients(int idclient, String nom, String prenom, String email, String tel, Date datenaissance, Date datecreation, 
			Date datemodification, boolean flag) {
		super();
		this.idclient = idclient;
		this.nom = nom;
		this.prenom = prenom;
		this.email = email;
		this.tel = tel;
		this.datenaissance = datenaissance;
		if(flag)
			this.datecreation = datecreation;
		else
			this.datemodification = datemodification;
	}
	
	public Clients(String nom, String prenom, String email, String tel, Date datenaissance, Date date, 
			 boolean flag) {
		super();
		
		this.nom = nom;
		this.prenom = prenom;
		this.email = email;
		this.tel = tel;
		this.datenaissance = datenaissance;
		if(flag)
			this.datecreation = date;
		else
			this.datemodification = date;
	}
	public Clients(String nom, String prenom, String tel,String email, Date datenaissance) {
		super();
		
		this.nom = nom;
		this.prenom = prenom;
		this.tel = tel;
		this.email = email;
		this.datenaissance = datenaissance;
	}

	public int getIdclient() {
		return idclient;
	}

	public void setIdclient(int idclient) {
		this.idclient = idclient;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public Date getDatenaissance() {
		return datenaissance;
	}

	public void setDatenaissance(Date datenaissance) {
		this.datenaissance = datenaissance;
	}

	public Date getDatecreation() {
		return datecreation;
	}

	public void setDatecreation(Date datecreation) {
		this.datecreation = datecreation;
	}

	public Date getDatemodification() {
		return datemodification;
	}

	public void setDatemodification(Date datemodification) {
		this.datemodification = datemodification;
	}

	@Override
	public int hashCode() {
		return Objects.hash(datecreation, datemodification, datenaissance, email, idclient, nom, prenom, tel);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Clients other = (Clients) obj;
		return Objects.equals(datecreation, other.datecreation)
				&& Objects.equals(datemodification, other.datemodification)
				&& Objects.equals(datenaissance, other.datenaissance) && Objects.equals(email, other.email)
				&& idclient == other.idclient && Objects.equals(nom, other.nom) && Objects.equals(prenom, other.prenom)
				&& Objects.equals(tel, other.tel);
	}

	@Override
	public String toString() {
		return "Clients [idclient=" + idclient + ",\n nom=" + nom + ",\n prenom=" + prenom + ",\n email=" + email + ",\n tel="
				+ tel + ",\n datenaissance=" + datenaissance + ",\n datecreation=" + datecreation + ",\n datemodification="
				+ datemodification + "]";
	}
	
}
