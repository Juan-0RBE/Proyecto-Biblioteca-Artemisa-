package co.edu.unbosque.model;

public class AdministradorDTO extends Usuario {
	private String cargo;

	public AdministradorDTO() {
		// TODO Auto-generated constructor stub
	}

	public AdministradorDTO(String cargo) {
		super();
		this.cargo = cargo;
	}

	public AdministradorDTO(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			String cargo) {
		super(tipoCuenta, nombre, nombreUsuario, correo, clave);
		this.cargo = cargo;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

}
