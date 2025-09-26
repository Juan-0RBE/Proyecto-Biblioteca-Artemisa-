package co.edu.unbosque.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.edu.unbosque.model.ProblemaDTO;
import co.edu.unbosque.service.ProblemaService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named(value = "problemaBean")
@SessionScoped

public class ProblemaBean implements Serializable {
	
	private Long id;
	private Long idEliminar;
	private String titulo;
	private int dificultad;
	private String tema;
	private String juez;
	private String urlAcceso;
	
	private List<ProblemaDTO> listaProblemas = new ArrayList<>();
	
	public ProblemaBean() {
		cargarProblema();
	}
	
	public void cargarProblema() {
		listaProblemas = ProblemaService.doGetAll("http://localhost:8081/problema/obtener/lista");
	}
	
	public void crearProblema() {
		String json = "{";
		json += "\"titulo\": \"" + titulo + "\",";
		json += "\"dificultad\": \"" + dificultad + "\",";
		json += "\"tema\": \"" + tema + "\",";
		json += "\"juez\": \"" + juez  + "\",";
		json += "\"urlAcceso\": \"" + urlAcceso + "\"";
		json += "}";

		
		String respuesta = ProblemaService.doPost("http://localhost:8081/problema/createjson", json);
		String[] data = respuesta.split("\n");
		mostrarMensaje(data[0], data[1]);
		cargarProblema();
		
		titulo = "";
		dificultad = 0;
		tema = "";
		juez = "";
		urlAcceso = "";
	}
	
	public void eliminarProblema() {
		String respuesta = ProblemaService.doDelete(idEliminar, "http://localhost:8081/problema/eliminar?id=");
		String[] data = respuesta.split("\n");

		mostrarMensaje(data[0], data[1]);
		cargarProblema();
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

	public Long getIdEliminar() {
		return idEliminar;
	}

	public void setIdEliminar(Long idEliminar) {
		this.idEliminar = idEliminar;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getDificultad() {
		return dificultad;
	}

	public void setDificultad(int dificultad) {
		this.dificultad = dificultad;
	}

	public String getTema() {
		return tema;
	}

	public void setTema(String tema) {
		this.tema = tema;
	}

	public String getJuez() {
		return juez;
	}

	public void setJuez(String juez) {
		this.juez = juez;
	}

	public String getUrlAcceso() {
		return urlAcceso;
	}

	public void setUrlAcceso(String urlAcceso) {
		this.urlAcceso = urlAcceso;
	}

	public List<ProblemaDTO> getListaProblemas() {
		return listaProblemas;
	}

	public void setListaProblemas(List<ProblemaDTO> listaProblemas) {
		this.listaProblemas = listaProblemas;
	}
	
}