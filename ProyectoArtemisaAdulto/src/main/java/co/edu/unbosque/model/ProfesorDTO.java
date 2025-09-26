package co.edu.unbosque.model;

public class ProfesorDTO extends Usuario {

	private String facultad;

	public ProfesorDTO() {
		// TODO Auto-generated constructor stub
	}

	public ProfesorDTO(String facultad) {
		super();
		this.facultad = facultad;
	}

	public ProfesorDTO(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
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
