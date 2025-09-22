package co.edu.unbosque.bibliotecaartemisa.entity;

import java.util.Arrays;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "linkValiosoArtemisa")

public class LinkValioso {

	private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id;
	private String nombre;
	private String descripcion;
	private String linkAcceso;
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] imagen;

	public LinkValioso() {
		// TODO Auto-generated constructor stub
	}

	public LinkValioso(String nombre, String descripcion, String linkAcceso, byte[] imagen) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.linkAcceso = linkAcceso;
		this.imagen = imagen;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(imagen);
		result = prime * result + Objects.hash(descripcion, linkAcceso, nombre);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LinkValioso other = (LinkValioso) obj;
		return Objects.equals(descripcion, other.descripcion) && Arrays.equals(imagen, other.imagen)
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

	public byte[] getImagen() {
		return imagen;
	}

	public void setImagen(byte[] imagen) {
		this.imagen = imagen;
	}

	@Override
	public String toString() {
		return "LinkValioso [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", linkAcceso="
				+ linkAcceso + ", imagen=" + Arrays.toString(imagen) + "]";
	}

}
