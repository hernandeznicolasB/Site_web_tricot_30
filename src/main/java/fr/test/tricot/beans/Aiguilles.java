package fr.test.tricot.beans;

import java.util.Objects;

public class Aiguilles {
	private int idAiguilles;
	private String type;
	private String designation;
	private int taille;
	
	
	public int getIdAiguilles() {
		return idAiguilles;
	}
	public void setIdAiguilles(int idAiguilles) {
		this.idAiguilles = idAiguilles;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public int getTaille() {
		return taille;
	}
	public void setTaille(int taille) {
		this.taille = taille;
	}
	public Aiguilles(int idAiguilles, String type, String designation, int taille) {
		super();
		this.idAiguilles = idAiguilles;
		this.type = type;
		this.designation = designation;
		this.taille = taille;
	}
	@Override
	public int hashCode() {
		return Objects.hash(designation, idAiguilles, taille, type);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Aiguilles other = (Aiguilles) obj;
		return Objects.equals(designation, other.designation) && idAiguilles == other.idAiguilles
				&& taille == other.taille && Objects.equals(type, other.type);
	}
	@Override
	public String toString() {
		return "Aiguilles [idAiguilles=" + idAiguilles + ", type=" + type + ", designation=" + designation + ", taille="
				+ taille + "]";
	} 
	
}
