package co.edu.unbosque.model;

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

}
