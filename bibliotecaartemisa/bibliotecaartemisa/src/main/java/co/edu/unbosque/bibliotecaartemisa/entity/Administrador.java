package co.edu.unbosque.bibliotecaartemisa.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "administradorArtemisa")

public class Administrador extends Usuario{
	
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
	
	public Administrador(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			byte[] imagen, String cargo) {
		super(tipoCuenta, nombre, nombreUsuario, correo, clave, imagen);
		this.cargo = cargo;
	}	

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(cargo);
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
		Administrador other = (Administrador) obj;
		return Objects.equals(cargo, other.cargo);
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	@Override
	public String toString() {
		return super.toString()+"\n"+"Administrador [cargo=" + cargo + "]";
	}
}
