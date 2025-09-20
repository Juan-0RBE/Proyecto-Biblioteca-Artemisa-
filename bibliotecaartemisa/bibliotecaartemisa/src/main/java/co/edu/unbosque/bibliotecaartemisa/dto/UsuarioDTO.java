package co.edu.unbosque.bibliotecaartemisa.dto;

import java.io.File;
import java.util.Objects;

public abstract class UsuarioDTO {

	private Long id;
	private String tipoCuenta;
	private String nombre;
	private String nombreUsuario;
	private String correo;
	private String clave;
	private File imagen;
	
	public UsuarioDTO() {
		// TODO Auto-generated constructor stub
	}

	public UsuarioDTO(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			File imagen) {
		super();
		this.tipoCuenta = tipoCuenta;
		this.nombre = nombre;
		this.nombreUsuario = nombreUsuario;
		this.correo = correo;
		this.clave = clave;
		this.imagen = imagen;
	}

	@Override
	public int hashCode() {
		return Objects.hash(clave, correo, imagen, nombre, nombreUsuario, tipoCuenta);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UsuarioDTO other = (UsuarioDTO) obj;
		return Objects.equals(clave, other.clave) && Objects.equals(correo, other.correo)
				&& Objects.equals(imagen, other.imagen) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(nombreUsuario, other.nombreUsuario) && Objects.equals(tipoCuenta, other.tipoCuenta);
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

	public File getImagen() {
		return imagen;
	}

	public void setImagen(File imagen) {
		this.imagen = imagen;
	}

	@Override
	public String toString() {
		return "UsuarioDTO [id=" + id + ", tipoCuenta=" + tipoCuenta + ", nombre=" + nombre + ", nombreUsuario="
				+ nombreUsuario + ", correo=" + correo + ", clave=" + clave + ", imagen=" + imagen + "]";
	}
	
	
}
