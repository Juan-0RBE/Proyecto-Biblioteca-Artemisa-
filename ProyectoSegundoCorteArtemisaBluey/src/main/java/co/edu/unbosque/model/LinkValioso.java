package co.edu.unbosque.model;

public class LinkValioso {
	private Long id;
	private String nombre;
	private String descripcion;
	private String linkAcceso;

	public LinkValioso() {
		// TODO Auto-generated constructor stub
	}

	public LinkValioso(String nombre, String descripcion, String linkAcceso) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.linkAcceso = linkAcceso;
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

}
