package fr.test.tricot.beans;

import java.util.Objects;

public class Remises {
	private int idRemise;
	private float TauxRemise;//exemple 0.15  qui signifie 15%
	
	public int getIdRemise() {
		return idRemise;
	}
	public void setIdRemise(int idRemise) {
		this.idRemise = idRemise;
	}
	public float getTauxRemise() {
		return TauxRemise;
	}
	public void setTauxRemise(float tauxRemise) {
		TauxRemise = tauxRemise;
	}
	public Remises(int idRemise, float tauxRemise) {
		super();
		this.idRemise = idRemise;
		TauxRemise = tauxRemise;
	}
	@Override
	public int hashCode() {
		return Objects.hash(TauxRemise, idRemise);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Remises other = (Remises) obj;
		return Float.floatToIntBits(TauxRemise) == Float.floatToIntBits(other.TauxRemise) && idRemise == other.idRemise;
	}
	@Override
	public String toString() {
		return "Remises [idRemise=" + idRemise + ", TauxRemise=" + TauxRemise + "]";
	}
	
}
