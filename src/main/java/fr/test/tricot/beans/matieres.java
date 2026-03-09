package fr.test.tricot.beans;

import java.util.Objects;

public class matieres {
	private int idmatiere;
	private String type;
	private String Designation;
	private int poids;
	
	
	public int getIdmatiere() {
		return idmatiere;
	}
	public void setIdmatiere(int idmatiere) {
		this.idmatiere = idmatiere;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getDesignation() {
		return Designation;
	}
	public void setDesignation(String designation) {
		Designation = designation;
	}
	public int getPoids() {
		return poids;
	}
	public void setPoids(int poids) {
		this.poids = poids;
	}
	public matieres(int idmatiere, String type, String designation, int poids) {
		super();
		this.idmatiere = idmatiere;
		this.type = type;
		Designation = designation;
		this.poids = poids;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Designation, idmatiere, poids, type);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		matieres other = (matieres) obj;
		return Objects.equals(Designation, other.Designation) && idmatiere == other.idmatiere && poids == other.poids
				&& Objects.equals(type, other.type);
	}
	@Override
	public String toString() {
		return "matieres [idmatiere=" + idmatiere + ", type=" + type + ", Designation=" + Designation + ", poids="
				+ poids + "]";
	}
}
