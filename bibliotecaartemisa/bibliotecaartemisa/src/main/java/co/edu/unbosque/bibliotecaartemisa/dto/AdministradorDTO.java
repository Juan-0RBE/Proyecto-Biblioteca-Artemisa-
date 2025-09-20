package co.edu.unbosque.bibliotecaartemisa.dto;

import java.util.Arrays;
import java.util.Objects;

public class AdministradorDTO {

	private Long id;
	private String tipoCuenta;
	private String nombre;
	private String nombreUsuario;
	private String correo;
	private String clave;
	private byte[] imagen;
	private String cargo;

	public AdministradorDTO() {
		// TODO Auto-generated constructor stub
	}

	public AdministradorDTO(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			byte[] imagen, String cargo) {
		super();
		this.tipoCuenta = tipoCuenta;
		this.nombre = nombre;
		this.nombreUsuario = nombreUsuario;
		this.correo = correo;
		this.clave = clave;
		this.imagen = imagen;
		this.cargo = cargo;
	}

	public AdministradorDTO(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			String cargo) {
		super();
		this.tipoCuenta = tipoCuenta;
		this.nombre = nombre;
		this.nombreUsuario = nombreUsuario;
		this.correo = correo;
		this.clave = clave;
		this.cargo = cargo;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(imagen);
		result = prime * result + Objects.hash(cargo, clave, correo, nombre, nombreUsuario, tipoCuenta);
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
		AdministradorDTO other = (AdministradorDTO) obj;
		return Objects.equals(cargo, other.cargo) && Objects.equals(clave, other.clave)
				&& Objects.equals(correo, other.correo) && Arrays.equals(imagen, other.imagen)
				&& Objects.equals(nombre, other.nombre) && Objects.equals(nombreUsuario, other.nombreUsuario)
				&& Objects.equals(tipoCuenta, other.tipoCuenta);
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

	public byte[] getImagen() {
		return imagen;
	}

	public void setImagen(byte[] imagen) {
		this.imagen = imagen;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	@Override
	public String toString() {
		return "AdministradorDTO [id=" + id + ", tipoCuenta=" + tipoCuenta + ", nombre=" + nombre + ", nombreUsuario="
				+ nombreUsuario + ", correo=" + correo + ", clave=" + clave + ", imagen=" + Arrays.toString(imagen)
				+ ", cargo=" + cargo + "]";
	}

}
