package co.edu.unbosque.bibliotecaartemisa.dto;

import java.time.LocalDate;
import java.util.Objects;

public class EventoDTO {

	private Long id;
	private String nombre;
	private String descripcion;
	private String linkAcceso;
	private LocalDate fecha;

	public EventoDTO() {
		// TODO Auto-generated constructor stub
	}

	public EventoDTO(String nombre, String descripcion, String linkAcceso, LocalDate fecha) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.linkAcceso = linkAcceso;
		this.fecha = fecha;
	}

	@Override
	public int hashCode() {
		return Objects.hash(descripcion, fecha, linkAcceso, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EventoDTO other = (EventoDTO) obj;
		return Objects.equals(descripcion, other.descripcion) && Objects.equals(fecha, other.fecha)
				&& Objects.equals(linkAcceso, other.linkAcceso) && Objects.equals(nombre, other.nombre);
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getLinkAcceso() {
		return linkAcceso;
	}

	public void setLinkAcceso(String linkAcceso) {
		this.linkAcceso = linkAcceso;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	@Override
	public String toString() {
		return "EventoDTO [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", linkAcceso="
				+ linkAcceso + ", fecha=" + fecha + "]";
	}

}
