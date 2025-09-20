package co.edu.unbosque.bibliotecaartemisa.entity;

import java.io.File;
import java.util.Arrays;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarioArtemisa")
@Inheritance(strategy = InheritanceType.JOINED)

public abstract class Usuario {
	
	private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id;
	private String tipoCuenta;
	private String nombre;
	private String nombreUsuario;
	private String correo;
	private String clave;
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] imagen;
	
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

	public Usuario(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave, byte[] imagen) {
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
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(imagen);
		result = prime * result + Objects.hash(clave, correo, nombre, nombreUsuario, tipoCuenta);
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
		Usuario other = (Usuario) obj;
		return Objects.equals(clave, other.clave) && Objects.equals(correo, other.correo)
				&& Arrays.equals(imagen, other.imagen) && Objects.equals(nombre, other.nombre)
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

	public byte[] getImagen() {
		return imagen;
	}

	public void setImagen(byte[] imagen) {
		this.imagen = imagen;
	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", tipoCuenta=" + tipoCuenta + ", nombre=" + nombre + ", nombreUsuario="
				+ nombreUsuario + ", correo=" + correo + ", clave=" + clave + ", imagen=" + Arrays.toString(imagen)
				+ "]";
	}
	
}
