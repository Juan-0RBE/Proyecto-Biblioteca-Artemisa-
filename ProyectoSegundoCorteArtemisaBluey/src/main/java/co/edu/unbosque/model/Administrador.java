package co.edu.unbosque.model;

public class Administrador extends Usuario {
	private String cargo;

	public Administrador() {
		// TODO Auto-generated constructor stub
	}

	public Administrador(String cargo) {
		super();
		this.cargo = cargo;
	}

	public Administrador(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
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
