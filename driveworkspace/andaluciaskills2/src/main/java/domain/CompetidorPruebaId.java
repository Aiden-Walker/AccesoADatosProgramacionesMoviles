package domain;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Embeddable;

@Embeddable
public class CompetidorPruebaId implements Serializable{
	private int competidorId;
	private int pruebaId;


	public CompetidorPruebaId() {
		super();
	}

	// Constructor con parámetros
	public CompetidorPruebaId(int competidorId, int pruebaId) {
		this.competidorId = competidorId;
		this.pruebaId = pruebaId;
	}


	public int getCompetidorId() {
		return competidorId;
	}

	public void setCompetidorId(int competidorId) {
		this.competidorId = competidorId;
	}

	public int getPruebaId() {
		return pruebaId;
	}

	public void setPruebaId(int pruebaId) {
		this.pruebaId = pruebaId;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		CompetidorPruebaId that = (CompetidorPruebaId) o;
		return competidorId == that.competidorId && pruebaId == that.pruebaId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(competidorId, pruebaId);
	}

}
