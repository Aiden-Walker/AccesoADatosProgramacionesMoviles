package domain;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class Experto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(unique=true)
	private String nombre;

	@OneToOne
	@JoinColumn
	private Especialidad especialidad;

	@OneToOne
	@JoinColumn
	private Usuario usuario;

	public Experto() {
		super();
	}

	public Experto(String nombre) {
		super();
		this.nombre = nombre;
	}

	public Experto(String nombre, Especialidad especialidad, Usuario usuario) {
		super();
		this.nombre = nombre;
		setEspecialidad(especialidad);
		setUsuario(usuario);
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Especialidad getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(Especialidad especialidad) {
		this.especialidad = especialidad;
		if (especialidad.getExperto() == null || !especialidad.getExperto().equals(this)) {
			this.especialidad.setExperto(this);
		}
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
		if (usuario!=null && (usuario.getExperto() == null || !usuario.getExperto().equals(this))) {
			this.usuario.setExperto(this);
		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(especialidad, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Experto other = (Experto) obj;
		return Objects.equals(especialidad, other.especialidad) && Objects.equals(nombre, other.nombre);
	}

	@Override
	public String toString() {
		return "Experto [id=" + id + ", nombre=" + nombre + ", especialidad=" + especialidad.getNombre() + ", usuario="
				+ usuario.getUsername() + "]";
	}

}
