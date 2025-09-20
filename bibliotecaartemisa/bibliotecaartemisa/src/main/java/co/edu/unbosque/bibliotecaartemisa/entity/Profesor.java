package co.edu.unbosque.bibliotecaartemisa.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesorArtemisa")

public class Profesor extends Usuario {
	
	private String facultad;
	
	public Profesor() {
		// TODO Auto-generated constructor stub
	}

	public Profesor(String facultad) {
		super();
		this.facultad = facultad;
	}

	public Profesor(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			String facultad) {
		super(tipoCuenta, nombre, nombreUsuario, correo, clave);
		this.facultad = facultad;
	}

	public Profesor(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave, byte[] imagen,
			String facultad) {
		super(tipoCuenta, nombre, nombreUsuario, correo, clave, imagen);
		this.facultad = facultad;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(facultad);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		Profesor other = (Profesor) obj;
		return Objects.equals(facultad, other.facultad);
	}

	public String getFacultad() {
		return facultad;
	}

	public void setFacultad(String facultad) {
		this.facultad = facultad;
	}

	@Override
	public String toString() {
		return super.toString()+"\n"+"Profesor [facultad=" + facultad + "]";
	}
}
