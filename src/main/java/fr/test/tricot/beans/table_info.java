package fr.test.tricot.beans;

import java.util.Objects;

public class table_info {
	private int idTableInfo;
	private int idProduit;
	private String image;//URI de l'image
	private String video;//URI de la vidéo
	private String texte;//URI du fichier Text format pdf
	
	public table_info(int idTableInfo, int idProduit, String image, String video, String texte) {
		super();
		this.idTableInfo = idTableInfo;
		this.idProduit = idProduit;
		this.image = image;
		this.video = video;
		this.texte = texte;
	}
	public int getIdTableInfo() {
		return idTableInfo;
	}
	public void setIdTableInfo(int idTableInfo) {
		this.idTableInfo = idTableInfo;
	}
	public int getIdProduit() {
		return idProduit;
	}
	public void setIdProduit(int idProduit) {
		this.idProduit = idProduit;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getVideo() {
		return video;
	}
	public void setVideo(String video) {
		this.video = video;
	}
	public String getTexte() {
		return texte;
	}
	public void setTexte(String texte) {
		this.texte = texte;
	}
	@Override
	public int hashCode() {
		return Objects.hash(idProduit, idTableInfo, image, texte, video);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		table_info other = (table_info) obj;
		return idProduit == other.idProduit && idTableInfo == other.idTableInfo && Objects.equals(image, other.image)
				&& Objects.equals(texte, other.texte) && Objects.equals(video, other.video);
	}
	@Override
	public String toString() {
		return "table_info [idTableInfo=" + idTableInfo + ", idProduit=" + idProduit + ", image=" + image + ", video="
				+ video + ", texte=" + texte + "]";
	}
	
}
