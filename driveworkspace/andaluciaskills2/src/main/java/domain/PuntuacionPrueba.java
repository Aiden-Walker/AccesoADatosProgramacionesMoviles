package domain;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MapsId;
import javax.persistence.Table;

@Entity
@Table(name = "puntuacion_prueba")
public class PuntuacionPrueba implements Serializable {

	@EmbeddedId
	private CompetidorPruebaId id= new CompetidorPruebaId(); // Clave primaria compuesta

	@ManyToOne
	@MapsId("competidorId") // Mapea la columna competidorId de la clave compuesta
	@JoinColumn(name = "competidor_id") // FK a Competidor
	private Competidor competidor;

	@ManyToOne
	@MapsId("pruebaId") // Mapea la columna pruebaId de la clave compuesta
	@JoinColumn(name = "prueba_id") // FK a Prueba
	private Prueba prueba;

	@Column(name = "puntuacion")
	private int puntuacion;

	public PuntuacionPrueba() {
		super();
	}

	public PuntuacionPrueba(Competidor competidor, Prueba prueba, int puntuacion) {
		super();
		this.competidor = competidor;
		this.prueba = prueba;
		this.puntuacion = puntuacion;
		if (competidor != null && prueba != null) {
			this.id = new CompetidorPruebaId(competidor.getId(), prueba.getId());
		}
		asociarExtremos();
	}

	// Método auxiliar que sincroniza ambos lados de la relación en memoria
	public void asociarExtremos() {
		if (this.competidor != null && !this.competidor.getPuntuaciones().contains(this)) {
			this.competidor.addPuntuacion(this);
		}
		if (this.prueba != null && !this.prueba.getPuntuaciones().contains(this)) {
			this.prueba.addPuntuacion(this);
		}
	}

	public CompetidorPruebaId getId() {
		return id;
	}

	public void setId(CompetidorPruebaId id) {
		this.id = id;
	}

	public Competidor getCompetidor() {
		return competidor;
	}

	public void setCompetidor(Competidor competidor) {
		this.competidor = competidor;
	}

	public Prueba getPrueba() {
		return prueba;
	}

	public void setPrueba(Prueba prueba) {
		this.prueba = prueba;
	}

	public int getPuntuacion() {
		return puntuacion;
	}

	public void setPuntuacion(int puntuacion) {
		this.puntuacion = puntuacion;
	}

	@Override
	public int hashCode() {
		return Objects.hash(competidor, prueba);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PuntuacionPrueba other = (PuntuacionPrueba) obj;
		return Objects.equals(competidor, other.competidor) && Objects.equals(prueba, other.prueba);
	}




}
