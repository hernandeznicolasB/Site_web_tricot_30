package fr.test.tricot.beans;

import java.util.Objects;

public class TVA {
	private int idTva;
	private float TauxTVA;
	public int getIdTva() {
		return idTva;
	}
	public void setIdTva(int idTva) {
		this.idTva = idTva;
	}
	public float getTauxTVA() {
		return TauxTVA;
	}
	public void setTauxTVA(float tauxTVA) {
		TauxTVA = tauxTVA;
	}
	public TVA(int idTva, float tauxTVA) {
		super();
		this.idTva = idTva;
		TauxTVA = tauxTVA;
	}
	@Override
	public int hashCode() {
		return Objects.hash(TauxTVA, idTva);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TVA other = (TVA) obj;
		return Float.floatToIntBits(TauxTVA) == Float.floatToIntBits(other.TauxTVA) && idTva == other.idTva;
	}
	@Override
	public String toString() {
		return "TVA [idTva=" + idTva + ", TauxTVA=" + TauxTVA + "]";
	}
	
}
