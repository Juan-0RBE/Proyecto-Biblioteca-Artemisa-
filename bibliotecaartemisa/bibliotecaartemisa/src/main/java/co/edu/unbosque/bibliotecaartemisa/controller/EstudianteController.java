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

import co.edu.unbosque.bibliotecaartemisa.dto.EstudianteDTO;
import co.edu.unbosque.bibliotecaartemisa.service.EstudianteService;

@RestController
@CrossOrigin(origins = { "*" })
@RequestMapping(path = { "/estudiante" })

public class EstudianteController {

	@Autowired
	private EstudianteService estudianteServ;

	@PostMapping(path = "/createjson", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<String> createNewWithJSON(@RequestBody EstudianteDTO newUser) {
		int status = estudianteServ.create(newUser);

		if (status == 0) {
			return new ResponseEntity<>("{User create successfully}", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<>("{Error on created user, maybe username already in use}",
					HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@PostMapping("/crear")
	public ResponseEntity<String> crear(@RequestParam String tipoCuenta, String nombre, String nombreUsuario,
			String correo, String clave, String universidad, String carrera, int Semestre) {
		EstudianteDTO newUser = new EstudianteDTO(tipoCuenta, nombre, nombreUsuario, correo, clave, universidad,
				carrera, Semestre);
		int status = estudianteServ.create(newUser);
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
		int status = estudianteServ.validarInicioSesion(username, password);
		if (status == 0) {
			return new ResponseEntity<>("Credenciales correctas", HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>("Nombre de usuario o contraseña incorrectas", HttpStatus.UNAUTHORIZED);
		}
	}

	@DeleteMapping("/eliminar")
	public ResponseEntity<String> eliminar(@RequestParam Long id) {
		int status = estudianteServ.deleteById(id);
		if (status == 0) {
			return new ResponseEntity<>("Usuario eliminado con exito", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("Usuario no encontrado", HttpStatus.valueOf(404));

		} else {
			return new ResponseEntity<>("Error al eliminar el estudiante", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@PutMapping("/actualizar/informacion")
	public ResponseEntity<String> actualizar(@RequestParam Long id, String nombre, String nombreUsuario,
			String universidad, String carrera, int semestre) {
		EstudianteDTO newData = new EstudianteDTO();
		newData.setNombre(nombre);
		newData.setNombreUsuario(nombreUsuario);
		newData.setCarrera(carrera);
		newData.setUniversidad(universidad);
		newData.setSemestre(semestre);
		int status = estudianteServ.updateById(id, newData);
		if (status == 0) {
			return new ResponseEntity<>("Usuario actualizado con exito", HttpStatus.valueOf(200));
		} else if (status == 1) {
			return new ResponseEntity<>("Usuario no encontrado", HttpStatus.valueOf(404));
		} else if (status == 2) {
			return new ResponseEntity<>("Nombre de usuario ya existe", HttpStatus.valueOf(409));
		} else {
			return new ResponseEntity<>("Error al actualizar el estudiante", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@PutMapping("/actualizar/clave")
	public ResponseEntity<String> actualizar(@RequestParam Long id, String clave) {
		EstudianteDTO newData = new EstudianteDTO();
		newData.setClave(clave);
		int status = estudianteServ.updatePasswordById(id, newData);
		if (status == 0) {
			return new ResponseEntity<>("Clave actualizada con exito", HttpStatus.valueOf(200));
		} else if (status == 1) {
			return new ResponseEntity<>("Usuario no encontrado", HttpStatus.valueOf(404));
		} else if (status == 2) {
			return new ResponseEntity<>("Nombre de usuario ya existe", HttpStatus.valueOf(409));
		} else {
			return new ResponseEntity<>("Error al eliminar el estudiante", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@GetMapping("/obtener/lista")
	public ResponseEntity<List<EstudianteDTO>> obtenerListaUsuario() {
		List<EstudianteDTO> dtoList = estudianteServ.getAll();
		if (dtoList.isEmpty()) {
			return new ResponseEntity<>(dtoList, HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>(dtoList, HttpStatus.ACCEPTED);
		}
	}

	@GetMapping("/obtener/cantidad")
	public ResponseEntity<Long> obtenerCantidadUsuario() {
		Long cantidad = estudianteServ.count();
		if (cantidad == 0) {
			return new ResponseEntity<>(cantidad, HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>(cantidad, HttpStatus.ACCEPTED);
		}
	}
	
	@GetMapping("/exists/{id}")
	ResponseEntity<Boolean> exists(@PathVariable Long id) {
		boolean found = estudianteServ.exist(id);
		if (found) {
			return new ResponseEntity<>(true, HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>(false, HttpStatus.NO_CONTENT);
		}
	}

	@GetMapping("/getbyid/{id}")
	ResponseEntity<EstudianteDTO> getById(@PathVariable Long id) {
		EstudianteDTO found = estudianteServ.getById(id);
		if (found != null) {
			return new ResponseEntity<>(found, HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping(value = "/actualizar/imagen", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> actualizarImagen(@RequestParam Long id,
			@RequestParam MultipartFile imagen) {
		try {
			int status = estudianteServ.updateImage(id, imagen);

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
		EstudianteDTO estudiante = estudianteServ.getById(id);

		if (estudiante == null) {
			return new ResponseEntity<byte[]>(HttpStatus.NOT_FOUND);
		}

		byte[] image = estudiante.getImagen();

		if (image == null || image.length == 0) {
			return new ResponseEntity<byte[]>(HttpStatus.NO_CONTENT);
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.IMAGE_JPEG);

		return new ResponseEntity<byte[]>(image, headers, HttpStatus.OK);
	}

}
