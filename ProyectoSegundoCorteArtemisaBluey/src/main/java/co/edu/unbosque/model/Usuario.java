package co.edu.unbosque.model;

public abstract class Usuario {

	private Long id;
	private String tipoCuenta;
	private String nombre;
	private String nombreUsuario;
	private String correo;
	private String clave;

	public Usuario() {
		// TODO Auto-generated constructor stub
	}

	public Usuario(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave) {
		super();
		this.tipoCuenta = tipoCuenta;
		this.nombre = nombre;
		this.nombreUsuario = nombreUsuario;
		this.correo = correo;
		this.clave = clave;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTipoCuenta() {
		return tipoCuenta;
	}

	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

}