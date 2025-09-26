package co.edu.unbosque.beans;

import java.io.IOException;
import java.io.Serializable;

import co.edu.unbosque.service.AdministradorService;
import co.edu.unbosque.service.EstudianteService;
import co.edu.unbosque.service.ProfesorService;
//import co.edu.unbosque.service.LoginService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named(value = "loginBean")
@SessionScoped
public class LoginBean implements Serializable {

	private String nombreUsuario;
	private String clave;
	private String tipoCuenta;

	public void iniciarSesion() {
		String respuesta = "";

		switch (tipoCuenta) {
		case "ADMIN":
			respuesta = AdministradorService.login(nombreUsuario, clave);
			break;
		case "PROFESOR":
			respuesta = ProfesorService.login(nombreUsuario, clave);
			break;
		case "ESTUDIANTE":
			respuesta = EstudianteService.login(nombreUsuario, clave);
			break;
		default:
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Debe seleccionar un tipo de cuenta."));
			return;
		}

		if (respuesta.contains("Credenciales correctas")) {
			mostrarMensaje("200", "Inicio de sesión exitoso");
			try {
				FacesContext.getCurrentInstance().getExternalContext().redirect("paginaPrincipal.xhtml");
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			mostrarMensaje("401", "Usuario o contraseña incorrectos");
		}

		nombreUsuario = "";
		clave = "";
	}

	public void cerrarSesion() {
		FacesContext.getCurrentInstance().getExternalContext().invalidateSession();

		try {
			FacesContext.getCurrentInstance().getExternalContext().redirect("index.xhtml");
		} catch (IOException e) {
			e.printStackTrace();
		}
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

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public String getTipoCuenta() {
		return tipoCuenta;
	}

	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}

}