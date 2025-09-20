package co.edu.unbosque.bibliotecaartemisa.entity;

import java.io.File;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "estudianteArtemisa")

public class Estudiante extends Usuario {
	
	private String universidad;
	private String carrera;
	private int semestre;

	public Estudiante() {
		// TODO Auto-generated constructor stub
	}

	public Estudiante(String universidad, String carrera, int semestre) {
		super();
		this.universidad = universidad;
		this.carrera = carrera;
		this.semestre = semestre;
	}

	public Estudiante(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			String universidad, String carrera, int semestre) {
		super(tipoCuenta, nombre, nombreUsuario, correo, clave);
		this.universidad = universidad;
		this.carrera = carrera;
		this.semestre = semestre;
	}

	public Estudiante(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			byte[] imagen, String universidad, String carrera, int semestre) {
		super(tipoCuenta, nombre, nombreUsuario, correo, clave, imagen);
		this.universidad = universidad;
		this.carrera = carrera;
		this.semestre = semestre;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(carrera, semestre, universidad);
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
		Estudiante other = (Estudiante) obj;
		return Objects.equals(carrera, other.carrera) && semestre == other.semestre
				&& Objects.equals(universidad, other.universidad);
	}

	public String getUniversidad() {
		return universidad;
	}

	public void setUniversidad(String universidad) {
		this.universidad = universidad;
	}

	public String getCarrera() {
		return carrera;
	}

	public void setCarrera(String carrera) {
		this.carrera = carrera;
	}

	public int getSemestre() {
		return semestre;
	}

	public void setSemestre(int semestre) {
		this.semestre = semestre;
	}

	@Override
	public String toString() {
		return super.toString()+"\n"+"Estudiante [universidad=" + universidad + ", carrera=" + carrera + ", semestre=" + semestre + "]";
	}

}
