package co.edu.unbosque.model;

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

	public String getFacultad() {
		return facultad;
	}

	public void setFacultad(String facultad) {
		this.facultad = facultad;
	}

}
