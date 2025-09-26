package co.edu.unbosque.model;

public class LinkValiosoDTO {
	private Long id;
	private String nombre;
	private String descripcion;
	private String linkAcceso;
	private String imagen;

	public LinkValiosoDTO() {
		// TODO Auto-generated constructor stub
	}

	public LinkValiosoDTO(String nombre, String descripcion, String linkAcceso, String imagen) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.linkAcceso = linkAcceso;
		this.imagen = imagen;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

}
