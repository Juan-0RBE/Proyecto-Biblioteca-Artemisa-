package co.edu.unbosque.bibliotecaartemisa.dto;

import java.util.Arrays;
import java.util.Objects;

public class EstudianteDTO {

	private Long id;
	private String tipoCuenta;
	private String nombre;
	private String nombreUsuario;
	private String correo;
	private String clave;
	private byte[] imagen;
	private String universidad;
	private String carrera;
	private int semestre;

	public EstudianteDTO() {
		// TODO Auto-generated constructor stub
	}

	public EstudianteDTO(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			String universidad, String carrera, int semestre) {
		super();
		this.tipoCuenta = tipoCuenta;
		this.nombre = nombre;
		this.nombreUsuario = nombreUsuario;
		this.correo = correo;
		this.clave = clave;
		this.universidad = universidad;
		this.carrera = carrera;
		this.semestre = semestre;
	}

	public EstudianteDTO(String tipoCuenta, String nombre, String nombreUsuario, String correo, String clave,
			byte[] imagen, String universidad, String carrera, int semestre) {
		super();
		this.tipoCuenta = tipoCuenta;
		this.nombre = nombre;
		this.nombreUsuario = nombreUsuario;
		this.correo = correo;
		this.clave = clave;
		this.imagen = imagen;
		this.universidad = universidad;
		this.carrera = carrera;
		this.semestre = semestre;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(imagen);
		result = prime * result
				+ Objects.hash(carrera, clave, correo, nombre, nombreUsuario, semestre, tipoCuenta, universidad);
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
		EstudianteDTO other = (EstudianteDTO) obj;
		return Objects.equals(carrera, other.carrera) && Objects.equals(clave, other.clave)
				&& Objects.equals(correo, other.correo) && Arrays.equals(imagen, other.imagen)
				&& Objects.equals(nombre, other.nombre) && Objects.equals(nombreUsuario, other.nombreUsuario)
				&& Objects.equals(semestre, other.semestre) && Objects.equals(tipoCuenta, other.tipoCuenta)
				&& Objects.equals(universidad, other.universidad);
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

	@Override
	public String toString() {
		return "EstudianteDTO [id=" + id + ", tipoCuenta=" + tipoCuenta + ", nombre=" + nombre + ", nombreUsuario="
				+ nombreUsuario + ", correo=" + correo + ", clave=" + clave + ", imagen=" + Arrays.toString(imagen)
				+ ", universidad=" + universidad + ", carrera=" + carrera + ", semestre=" + semestre + "]";
	}

}
