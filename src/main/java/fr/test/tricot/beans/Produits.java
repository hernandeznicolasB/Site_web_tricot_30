package fr.test.tricot.beans;

import java.util.Objects;

public class Produits {
	private int idproduit;
	private String marque;
	private String type;
	private String reference;
	private String designation;
	private String composition;
	private String color;
	private Double poids;
	private Double longueur;
	private String groupe_fil;
	private String aiguilles;
	private String crochet;
	private String lavage;
	private int idImages;
	private String description;
	private Double prix;
	private boolean disponible;
	private int consulte;
	private int idAiguille;
	private int idCouleurs;
	private int idmatieres;
	private int idTVA;
	private int idRemises;
	public int getIdproduit() {
		return idproduit;
	}
	public void setIdproduit(int idproduit) {
		this.idproduit = idproduit;
	}
	public String getMarque() {
		return marque;
	}
	public void setMarque(String marque) {
		this.marque = marque;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getComposition() {
		return composition;
	}
	public void setComposition(String composition) {
		this.composition = composition;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public Double getPoids() {
		return poids;
	}
	public void setPoids(Double poids) {
		this.poids = poids;
	}
	public Double getLongueur() {
		return longueur;
	}
	public void setLongueur(Double longueur) {
		this.longueur = longueur;
	}
	public String getGroupe_fil() {
		return groupe_fil;
	}
	public void setGroupe_fil(String groupe_fil) {
		this.groupe_fil = groupe_fil;
	}
	public String getAiguilles() {
		return aiguilles;
	}
	public void setAiguilles(String aiguilles) {
		this.aiguilles = aiguilles;
	}
	public String getCrochet() {
		return crochet;
	}
	public void setCrochet(String crochet) {
		this.crochet = crochet;
	}
	public String getLavage() {
		return lavage;
	}
	public void setLavage(String lavage) {
		this.lavage = lavage;
	}
	public int getIdImages() {
		return idImages;
	}
	public void setIdImages(int idImages) {
		this.idImages = idImages;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getPrix() {
		return prix;
	}
	public void setPrix(Double prix) {
		this.prix = prix;
	}
	public boolean isDisponible() {
		return disponible;
	}
	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	public int getConsulte() {
		return consulte;
	}
	public void setConsulte(int consulte) {
		this.consulte = consulte;
	}
	public int getIdAiguille() {
		return idAiguille;
	}
	public void setIdAiguille(int idAiguille) {
		this.idAiguille = idAiguille;
	}
	public int getIdCouleurs() {
		return idCouleurs;
	}
	public void setIdCouleurs(int idCouleurs) {
		this.idCouleurs = idCouleurs;
	}
	public int getIdmatieres() {
		return idmatieres;
	}
	public void setIdmatieres(int idmatieres) {
		this.idmatieres = idmatieres;
	}
	public int getIdTVA() {
		return idTVA;
	}
	public void setIdTVA(int idTVA) {
		this.idTVA = idTVA;
	}
	public int getIdRemises() {
		return idRemises;
	}
	public void setIdRemises(int idRemises) {
		this.idRemises = idRemises;
	}
	public Produits(int idproduit, String marque, String type, String reference, String designation, String composition,
			String color, Double poids, Double longueur, String groupe_fil, String aiguilles, String crochet,
			String lavage, int idImages, String description, Double prix, boolean disponible, int consulte,
			int idAiguille, int idCouleurs, int idmatieres, int idTVA, int idRemises) {
		super();
		this.idproduit = idproduit;
		this.marque = marque;
		this.type = type;
		this.reference = reference;
		this.designation = designation;
		this.composition = composition;
		this.color = color;
		this.poids = poids;
		this.longueur = longueur;
		this.groupe_fil = groupe_fil;
		this.aiguilles = aiguilles;
		this.crochet = crochet;
		this.lavage = lavage;
		this.idImages = idImages;
		this.description = description;
		this.prix = prix;
		this.disponible = disponible;
		this.consulte = consulte;
		this.idAiguille = idAiguille;
		this.idCouleurs = idCouleurs;
		this.idmatieres = idmatieres;
		this.idTVA = idTVA;
		this.idRemises = idRemises;
	}
	public Produits(String marque, String type, String reference, String designation, String composition,
			String color, Double poids, Double longueur, String groupe_fil, String aiguilles, String crochet,
			String lavage, int idImages, String description, Double prix, boolean disponible, int consulte,
			int idAiguille, int idCouleurs, int idmatieres, int idTVA, int idRemises) {
		super();
		
		this.marque = marque;
		this.type = type;
		this.reference = reference;
		this.designation = designation;
		this.composition = composition;
		this.color = color;
		this.poids = poids;
		this.longueur = longueur;
		this.groupe_fil = groupe_fil;
		this.aiguilles = aiguilles;
		this.crochet = crochet;
		this.lavage = lavage;
		this.idImages = idImages;
		this.description = description;
		this.prix = prix;
		this.disponible = disponible;
		this.consulte = consulte;
		this.idAiguille = idAiguille;
		this.idCouleurs = idCouleurs;
		this.idmatieres = idmatieres;
		this.idTVA = idTVA;
		this.idRemises = idRemises;
	}
	@Override
	public int hashCode() {
		return Objects.hash(aiguilles, color, composition, consulte, crochet, description, designation, disponible,
				groupe_fil, idAiguille, idCouleurs, idImages, idRemises, idTVA, idmatieres, idproduit, lavage, longueur,
				marque, poids, prix, reference, type);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Produits other = (Produits) obj;
		return Objects.equals(aiguilles, other.aiguilles) && Objects.equals(color, other.color)
				&& Objects.equals(composition, other.composition) && consulte == other.consulte
				&& Objects.equals(crochet, other.crochet) && Objects.equals(description, other.description)
				&& Objects.equals(designation, other.designation) && disponible == other.disponible
				&& Objects.equals(groupe_fil, other.groupe_fil) && idAiguille == other.idAiguille
				&& idCouleurs == other.idCouleurs && idImages == other.idImages && idRemises == other.idRemises
				&& idTVA == other.idTVA && idmatieres == other.idmatieres && idproduit == other.idproduit
				&& Objects.equals(lavage, other.lavage) && Objects.equals(longueur, other.longueur)
				&& Objects.equals(marque, other.marque) && Objects.equals(poids, other.poids)
				&& Objects.equals(prix, other.prix) && Objects.equals(reference, other.reference)
				&& Objects.equals(type, other.type);
	}
	@Override
	public String toString() {
		return "Produits [idproduit=" + idproduit + ", marque=" + marque + ", type=" + type + ", reference=" + reference
				+ ", designation=" + designation + ", composition=" + composition + ", color=" + color + ", poids="
				+ poids + ", longueur=" + longueur + ", groupe_fil=" + groupe_fil + ", aiguilles=" + aiguilles
				+ ", crochet=" + crochet + ", lavage=" + lavage + ", idImages=" + idImages + ", description="
				+ description + ", prix=" + prix + ", disponible=" + disponible + ", consulte=" + consulte
				+ ", idAiguille=" + idAiguille + ", idCouleurs=" + idCouleurs + ", idmatieres=" + idmatieres
				+ ", idTVA=" + idTVA + ", idRemises=" + idRemises + "]";
	}
	
	
}
