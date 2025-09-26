package co.edu.unbosque.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.edu.unbosque.model.LinkValiosoDTO;
import co.edu.unbosque.service.LinkValiosoService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named(value = "linkValiosoBean")
@SessionScoped
public class LinkValiosoBean implements Serializable {
	private Long id;
	private Long idEliminar;
	private String nombre;
	private String descripcion;
	private String linkAcceso;

	private List<LinkValiosoDTO> listaLinks = new ArrayList<>();

	public LinkValiosoBean() {
		cargarLink();
	}

	public void cargarLink() {
		listaLinks = LinkValiosoService.doGetAll("http://localhost:8081/linkValioso/obtener/lista");
	}

	public void crearLink() {

		String json = "{";
		json += "\"nombre\": \"" + nombre + "\",";
		json += "\"descripcion\": \"" + descripcion + "\",";
		json += "\"linkAcceso\": \"" + linkAcceso + "\"";
		json += "}";

		System.out.println("📦 JSON ENVIADO: " + json);

		String respuesta = LinkValiosoService.doPost("http://localhost:8081/linkValioso/createjson", json);

		String[] data = respuesta.split("\n");
		mostrarMensaje(data[0], data[1]);

		nombre = "";
		descripcion = "";
		linkAcceso = "";

		cargarLink();
	}

	public void eliminarLink() {
		String respuesta = LinkValiosoService.doDelete(idEliminar, "http://localhost:8081/linkValioso/eliminar?id=");
		String[] data = respuesta.split("\n");

		mostrarMensaje(data[0], data[1]);
		cargarLink();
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

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getLinkAcceso() {
		return linkAcceso;
	}

	public void setLinkAcceso(String linkAcceso) {
		this.linkAcceso = linkAcceso;
	}

	public List<LinkValiosoDTO> getListaLinks() {
		return listaLinks;
	}

	public void setListaLinks(List<LinkValiosoDTO> listaLinks) {
		this.listaLinks = listaLinks;
	}

}
