package fr.test.tricot.beans;

import java.util.Objects;

import fr.bs.dev.StrucData.Tuple;

public class Couleurs {
	private int idCouleurs;
	private String CodeCouleur_color;
	private String CodeCouleur_txt;
	private String Designation;
	private Tuple Code_RVB;  // ajoiuter la lib qui contient Tuple
	public Couleurs(int idCouleurs, String codeCouleur_color, String codeCouleur_txt, String designation,
			Tuple code_RVB) {
		super();
		this.idCouleurs = idCouleurs;
		CodeCouleur_color = codeCouleur_color;
		CodeCouleur_txt = codeCouleur_txt;
		Designation = designation;
		Code_RVB = code_RVB;
	}
	public int getIdCouleurs() {
		return idCouleurs;
	}
	public void setIdCouleurs(int idCouleurs) {
		this.idCouleurs = idCouleurs;
	}
	public String getCodeCouleur_color() {
		return CodeCouleur_color;
	}
	public void setCodeCouleur_color(String codeCouleur_color) {
		CodeCouleur_color = codeCouleur_color;
	}
	public String getCodeCouleur_txt() {
		return CodeCouleur_txt;
	}
	public void setCodeCouleur_txt(String codeCouleur_txt) {
		CodeCouleur_txt = codeCouleur_txt;
	}
	public String getDesignation() {
		return Designation;
	}
	public void setDesignation(String designation) {
		Designation = designation;
	}
	public Tuple getCode_RVB() {
		return Code_RVB;
	}
	public void setCode_RVB(int red,int green,int blue) {
		if(red <0)
			red = 0;
		if(red >255)
			red =255;
		
		Code_RVB = new Tuple(red,green,blue);
	}
	@Override
	public int hashCode() {
		return Objects.hash(CodeCouleur_color, CodeCouleur_txt, Code_RVB, Designation, idCouleurs);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Couleurs other = (Couleurs) obj;
		return Objects.equals(CodeCouleur_color, other.CodeCouleur_color)
				&& Objects.equals(CodeCouleur_txt, other.CodeCouleur_txt) && Objects.equals(Code_RVB, other.Code_RVB)
				&& Objects.equals(Designation, other.Designation) && idCouleurs == other.idCouleurs;
	}
	@Override
	public String toString() {
		return "Couleurs [idCouleurs=" + idCouleurs + ", CodeCouleur_color=" + CodeCouleur_color + ", CodeCouleur_txt="
				+ CodeCouleur_txt + ", Designation=" + Designation + ", Code_RVB=" + Code_RVB + "]";
	}

}
