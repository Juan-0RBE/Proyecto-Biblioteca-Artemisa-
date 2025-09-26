package co.edu.unbosque.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.edu.unbosque.model.AdministradorDTO;
import co.edu.unbosque.model.EstudianteDTO;
import co.edu.unbosque.model.ProfesorDTO;
import co.edu.unbosque.model.Usuario;
import co.edu.unbosque.service.AdministradorService;
import co.edu.unbosque.service.EstudianteService;
import co.edu.unbosque.service.LinkValiosoService;
import co.edu.unbosque.service.ProfesorService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named(value = "registroBean")
@SessionScoped
public class RegistroBean implements Serializable {

	private Long id;
	private String tipoCuenta;
	private String nombre;
	private String nombreUsuario;
	private String correo;
	private String clave;
	private byte[] imagen;

	private String cargo;
	private String facultad;
	private String universidad;
	private String carrera;
	private int semestre;

	private List<Usuario> listaUsuarios = new ArrayList<>();
	private List<AdministradorDTO> listaAdministradores = new ArrayList<>();
	private List<EstudianteDTO> listaEstudiantes = new ArrayList<>();
	private List<ProfesorDTO> listaProfesores = new ArrayList<>();

	public RegistroBean() {
		cargarUsuario();
	}

	public void cargarUsuario() {
		listaAdministradores = AdministradorService.doGetAll("http://localhost:8081/administrador/obtener/lista");
		listaEstudiantes = EstudianteService.doGetAll("http://localhost:8081/estudiante/obtener/lista");
		listaProfesores = ProfesorService.doGetAll("http://localhost:8081/profesor/obtener/lista");
		listaUsuarios.addAll(listaAdministradores);
		listaUsuarios.addAll(listaEstudiantes);
		listaUsuarios.addAll(listaProfesores);
	}

	public void crearCuenta() {

		if (tipoCuenta == null || tipoCuenta.isEmpty()
				|| !(tipoCuenta.equals("ADMIN") || tipoCuenta.equals("PROFESOR") || tipoCuenta.equals("ESTUDIANTE"))) {
			mostrarMensaje("400", "Debe seleccionar un tipo de cuenta válido");
			return;
		}

		String json = "{";
		json += "\"tipoCuenta\": \"" + tipoCuenta + "\",";
		json += "\"nombre\": \"" + nombre + "\",";
		json += "\"nombreUsuario\": \"" + nombreUsuario + "\",";
		json += "\"correo\": \"" + correo + "\",";
		json += "\"clave\": \"" + clave + "\",";

		if ("ADMIN".equals(tipoCuenta)) {
			json += "\"cargo\": \"" + cargo + "\"";
		} else if ("PROFESOR".equals(tipoCuenta)) {
			json += "\"facultad\": \"" + facultad + "\"";
		} else if ("ESTUDIANTE".equals(tipoCuenta)) {
			json += "\"universidad\": \"" + universidad + "\",";
			json += "\"carrera\": \"" + carrera + "\",";
			json += "\"semestre\": " + semestre;
		}

		json += "}";

		System.out.println("📦 JSON ENVIADO: " + json);

		String respuesta = "";
		switch (tipoCuenta.toUpperCase()) {
		case "ADMIN": {
			respuesta = AdministradorService.doPost("http://localhost:8081/administrador/createjson", json);
			break;
		}
		case "PROFESOR": {
			respuesta = ProfesorService.doPost("http://localhost:8081/profesor/createjson", json);
			break;
		}
		case "ESTUDIANTE": {
			respuesta = EstudianteService.doPost("http://localhost:8081/estudiante/createjson", json);
			break;
		}
		}

		String[] data = respuesta.split("\n");
		mostrarMensaje(data[0], data[1]);

		tipoCuenta = "";
		nombre = "";
		nombreUsuario = "";
		correo = "";
		clave = "";
		cargo = "";
		facultad = "";
		universidad = "";
		carrera = "";
		semestre = 0;

		cargarUsuario();
	}

	private void mostrarMensaje(String code, String content) {
		FacesMessage.Severity severity;
		if (code.equals("201") || code.equals("200")) {
			severity = FacesMessage.SEVERITY_INFO;
		} else if (code.equals("404")) {
			severity = FacesMessage.SEVERITY_WARN;
		} else {
			severity = FacesMessage.SEVERITY_ERROR;
		}
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, "Respuesta", content));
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

	public String getFacultad() {
		return facultad;
	}

	public void setFacultad(String facultad) {
		this.facultad = facultad;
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

}
