package fr.test.tricot.beans;

import java.sql.Date;
import java.util.Objects;

import fr.test.tricot.tools.Mydate;

public class Comptes {
	private String pseudo;
	private String psw;
	private int idClient;
	private int idCompte=0;
	private Date datecreation = null;
	private Date datemodification = null;
	
	private boolean actif = false;
	private boolean permanent = false;
	private boolean role= false;
	private int compteur = 100;
	
	public Comptes() {
		super();
	}

	public Comptes(int idclient,String pseudo,String psw) {
		super();
		this.idClient = idclient;
		this.pseudo=pseudo;
		this.psw=psw;
		this.datecreation = Mydate.now();
		
	}
	

	
	
	@Override
	public int hashCode() {
		return Objects.hash(actif, compteur, datecreation, datemodification, idClient, idCompte, permanent, pseudo, psw,
				role);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Comptes other = (Comptes) obj;
		return actif == other.actif && compteur == other.compteur && Objects.equals(datecreation, other.datecreation)
				&& Objects.equals(datemodification, other.datemodification) && idClient == other.idClient
				&& idCompte == other.idCompte && permanent == other.permanent && Objects.equals(pseudo, other.pseudo)
				&& Objects.equals(psw, other.psw) && role == other.role;
	}

	public int getIdCompte() {
		return idCompte;
	}

	public void setIdCompte(int idCompte) {
		this.idCompte = idCompte;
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

	public boolean isActif() {
		return actif;
	}

	public void setActif(boolean actif) {
		this.actif = actif;
	}

	public boolean isPermanent() {
		return permanent;
	}

	public void setPermanent(boolean permanent) {
		this.permanent = permanent;
	}

	public boolean isRole() {
		return role;
	}

	public void setRole(boolean role) {
		this.role = role;
	}

	public int getCompteur() {
		return compteur;
	}

	public void setCompteur(int compteur) {
		this.compteur = compteur;
	}

	public String getPseudo() {
		return pseudo;
	}
	public void setPseudo(String pseudo) {
		this.pseudo = pseudo;
	}
	public String getPsw() {
		return psw;
	}
	public void setPsw(String psw) {
		this.psw = psw;
	}
	public int getIdClient() {
		return idClient;
	}
	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}

	@Override
	public String toString() {
		return "Comptes [pseudo=" + pseudo + ", psw=" + psw + ", idClient=" + idClient + ", idCompte=" + idCompte
				+ ", datecreation=" + datecreation + ", datemodification=" + datemodification + ", actif=" + actif
				+ ", permanent=" + permanent + ", role=" + role + ", compteur=" + compteur + "]";
	}
	
}
