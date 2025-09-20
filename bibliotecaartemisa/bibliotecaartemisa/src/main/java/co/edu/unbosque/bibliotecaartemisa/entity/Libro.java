package co.edu.unbosque.bibliotecaartemisa.entity;

import java.util.Arrays;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.Table;

@Entity
@Table(name = "libroArtemisa")

public class Libro {

	private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id;
	private String nombre;
	private String descripcion;
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] imgPortada;
	@Column(columnDefinition = "LONGBLOB")
	private byte[] archivoPDF;

	public Libro() {
		// TODO Auto-generated constructor stub
	}

	public Libro(String nombre, String descripción, byte[] imgPortada, byte[] archivoPDF) {
		super();
		this.nombre = nombre;
		this.descripcion = descripción;
		this.imgPortada = imgPortada;
		this.archivoPDF = archivoPDF;
	}

	public Libro(String nombre, String descripcion, byte[] archivoPDF) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.archivoPDF = archivoPDF;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(archivoPDF);
		result = prime * result + Arrays.hashCode(imgPortada);
		result = prime * result + Objects.hash(descripcion, nombre);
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
		Libro other = (Libro) obj;
		return Arrays.equals(archivoPDF, other.archivoPDF) && Objects.equals(descripcion, other.descripcion)
				&& Arrays.equals(imgPortada, other.imgPortada) && Objects.equals(nombre, other.nombre);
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

	public byte[] getImgPortada() {
		return imgPortada;
	}

	public void setImgPortada(byte[] imgPortada) {
		this.imgPortada = imgPortada;
	}

	public byte[] getArchivoPDF() {
		return archivoPDF;
	}

	public void setArchivoPDF(byte[] archivoPDF) {
		this.archivoPDF = archivoPDF;
	}

	@Override
	public String toString() {
		return "Libro [id=" + id + ", nombre=" + nombre + ", descripción=" + descripcion + ", imgPortada="
				+ Arrays.toString(imgPortada) + ", archivoPDF=" + Arrays.toString(archivoPDF) + "]";
	}

}
