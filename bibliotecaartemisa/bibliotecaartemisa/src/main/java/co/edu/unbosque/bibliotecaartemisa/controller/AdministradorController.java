package co.edu.unbosque.bibliotecaartemisa.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import co.edu.unbosque.bibliotecaartemisa.dto.AdministradorDTO;
import co.edu.unbosque.bibliotecaartemisa.service.AdministradorService;

@RestController
@CrossOrigin(origins = { "*" })
@RequestMapping(path = { "/administrador" })

public class AdministradorController {

	@Autowired
	private AdministradorService adminServ;

	@PostMapping(path = "/createjson", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<String> createNewWithJSON(@RequestBody AdministradorDTO newUser) {
		int status = adminServ.create(newUser);

		if (status == 0) {
			return new ResponseEntity<>("{User create successfully}", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<>("{Error on created user, maybe username already in use}",
					HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@PostMapping("/crear")
	public ResponseEntity<String> crear(@RequestParam String tipoCuenta, String nombre, String nombreUsuario, String clave, String correo,
			String cargo) {
		AdministradorDTO newUser = new AdministradorDTO(tipoCuenta, nombre, nombreUsuario, correo, clave, cargo);
		int status = adminServ.create(newUser);
		if (status == 0) {
			return new ResponseEntity<>("Usuario creado exitosamente", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("Nombre de usuario ya existe", HttpStatus.valueOf(409));
		} else {
			return new ResponseEntity<>("Error al crear el usuario", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@PostMapping(path = "/checklogin")
	ResponseEntity<String> checkLogIn(@RequestParam String username, @RequestParam String password) {
		int status = adminServ.validarInicioSesion(username, password);
		if (status == 0) {
			return new ResponseEntity<>("Credenciales correctas", HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>("Nombre de usuario o contraseña incorrectas", HttpStatus.UNAUTHORIZED);
		}
	}

	@DeleteMapping("/eliminar")
	public ResponseEntity<String> eliminar(@RequestParam Long id) {
		int status = adminServ.deleteById(id);
		if (status == 0) {
			return new ResponseEntity<>("Usuario eliminado con exito", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("Usuario no encontrado", HttpStatus.valueOf(404));

		} else {
			return new ResponseEntity<>("Error al eliminar el administrador", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@PutMapping("/actualizar/informacion")
	public ResponseEntity<String> actualizar(@RequestParam Long id, String nombre, String nombreUsuario, String cargo) {
		AdministradorDTO newData = new AdministradorDTO();
		newData.setNombre(nombre);
		newData.setNombreUsuario(nombreUsuario);
		newData.setCargo(cargo);
		int status = adminServ.updateById(id, newData);
		if (status == 0) {
			return new ResponseEntity<>("Usuario actualizado con exito", HttpStatus.valueOf(200));
		} else if (status == 1) {
			return new ResponseEntity<>("Usuario no encontrado", HttpStatus.valueOf(404));
		} else if (status == 2) {
			return new ResponseEntity<>("Nombre de usuario ya existe", HttpStatus.valueOf(409));
		} else {
			return new ResponseEntity<>("Error al eliminar el administrador", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@PutMapping("/actualizar/clave")
	public ResponseEntity<String> actualizar(@RequestParam Long id, String clave) {
		AdministradorDTO newData = new AdministradorDTO();
		newData.setClave(clave);
		int status = adminServ.updatePasswordById(id, newData);
		if (status == 0) {
			return new ResponseEntity<>("Clave actualizada con exito", HttpStatus.valueOf(200));
		} else if (status == 1) {
			return new ResponseEntity<>("Usuario no encontrado", HttpStatus.valueOf(404));
		} else if (status == 2) {
			return new ResponseEntity<>("Nombre de usuario ya existe", HttpStatus.valueOf(409));
		} else {
			return new ResponseEntity<>("Error al eliminar el administrador", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@GetMapping("/obtener/lista")
	public ResponseEntity<List<AdministradorDTO>> obtenerListaUsuario() {
		List<AdministradorDTO> dtoList = adminServ.getAll();
		if (dtoList.isEmpty()) {
			return new ResponseEntity<>(dtoList, HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>(dtoList, HttpStatus.ACCEPTED);
		}
	}

	@GetMapping("/obtener/cantidad")
	public ResponseEntity<Long> obtenerCantidadUsuario() {
		Long cantidad = adminServ.count();
		if (cantidad == 0) {
			return new ResponseEntity<>(cantidad, HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>(cantidad, HttpStatus.ACCEPTED);
		}
	}
	
	@GetMapping("/exists/{id}")
	ResponseEntity<Boolean> exists(@PathVariable Long id) {
		boolean found = adminServ.exist(id);
		if (found) {
			return new ResponseEntity<>(true, HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>(false, HttpStatus.NO_CONTENT);
		}
	}

	@GetMapping("/getbyid/{id}")
	ResponseEntity<AdministradorDTO> getById(@PathVariable Long id) {
		AdministradorDTO found = adminServ.getById(id);
		if (found != null) {
			return new ResponseEntity<>(found, HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping(value = "/actualizar/imagen", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> actualizarImagen(@RequestParam Long id, @RequestParam MultipartFile imagen) {
		try {
			int status = adminServ.updateImage(id, imagen);

			if (status == 0) {
				return new ResponseEntity<String>("Imagen actualizada con éxito", HttpStatus.OK);
			} else if (status == 1) {
				return new ResponseEntity<String>("Usuario no encontrado", HttpStatus.NOT_FOUND);
			} else if (status == 2) {
				return new ResponseEntity<String>("Archivo inválido o vacío", HttpStatus.BAD_REQUEST);
			} else {
				return new ResponseEntity<String>("Error al actualizar la imagen", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (IOException e) {
			e.printStackTrace();
			return new ResponseEntity<String>("Error al procesar el archivo", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/obtener/imagen")
	public ResponseEntity<byte[]> obtenerImagen(@RequestParam Long id) {
		AdministradorDTO administrador = adminServ.getById(id);

		if (administrador == null) {
			return new ResponseEntity<byte[]>(HttpStatus.NOT_FOUND);
		}

		byte[] image = administrador.getImagen();

		if (image == null || image.length == 0) {
			return new ResponseEntity<byte[]>(HttpStatus.NO_CONTENT);
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.IMAGE_JPEG);

		return new ResponseEntity<byte[]>(image, headers, HttpStatus.OK);
	}

}
