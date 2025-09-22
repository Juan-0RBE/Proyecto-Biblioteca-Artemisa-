package co.edu.unbosque.bibliotecaartemisa.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.edu.unbosque.bibliotecaartemisa.dto.EventoDTO;
import co.edu.unbosque.bibliotecaartemisa.service.EventoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@CrossOrigin(origins = { "*" })
@RequestMapping(path = { "/evento" })
public class EventoController {
	
	@Autowired
	private EventoService eventoServ;
	
	@PostMapping(path = "/createjson", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<String> createNewWithJSON(@RequestBody EventoDTO newUser) {
		int status = eventoServ.create(newUser);

		if (status == 0) {
			return new ResponseEntity<>("{User create successfully}", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<>("{Error on created user, maybe username already in use}",
					HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@PostMapping("/crear")
	public ResponseEntity<String> crear(@RequestParam String nombre, String descripcion, String linkAcceso, LocalDate fecha) {
		EventoDTO newEvento = new EventoDTO(nombre, descripcion, linkAcceso, fecha);
		int status = eventoServ.create(newEvento);
		if (status == 0) {
			return new ResponseEntity<>("Evento creado exitosamente", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("Nombre de evento ya existe", HttpStatus.valueOf(409));
		} else {
			return new ResponseEntity<>("Error al crear el evento", HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@DeleteMapping("/eliminar")
	public ResponseEntity<String> eliminar(@RequestParam Long id){
		int status = eventoServ.deleteById(id);
		if (status == 0) {
			return new ResponseEntity<>("evento eliminado con exito", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("evento no encontrado", HttpStatus.valueOf(404));

		} else {
			return new ResponseEntity<>("Error al eliminar el evento", HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@PutMapping("/actualizar/información")
	public ResponseEntity<String> putMethodName(@RequestParam Long id, String nombre, String descripcion, String linkAcceso, LocalDate fecha) {
		EventoDTO newData = new EventoDTO();
		newData.setNombre(nombre);
		newData.setDescripcion(descripcion);
		newData.setLinkAcceso(linkAcceso);
		newData.setFecha(fecha);
		int status = eventoServ.updateById(id, newData);
		if (status == 0) {
			return new ResponseEntity<>("Evento actualizado con exito", HttpStatus.valueOf(200));
		} else if (status == 1) {
			return new ResponseEntity<>("Evento no encontrado", HttpStatus.valueOf(404));
		} else if (status == 2) {
			return new ResponseEntity<>("Nombre de evento ya existe", HttpStatus.valueOf(409));
		} else {
			return new ResponseEntity<>("Error al actualizar el evento", HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@GetMapping("/obtener/lista")
	public ResponseEntity<List<EventoDTO>> obtenerListaUsuario() {
		List<EventoDTO> dtoList = eventoServ.getAll();
		if (dtoList.isEmpty()) {
			return new ResponseEntity<>(dtoList, HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>(dtoList, HttpStatus.ACCEPTED);
		}
	}

	@GetMapping("/obtener/cantidad")
	public ResponseEntity<Long> obtenerCantidadEvento() {
		Long cantidad = eventoServ.count();
		if (cantidad == 0) {
			return new ResponseEntity<>(cantidad, HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>(cantidad, HttpStatus.ACCEPTED);
		}
	}
	
	@GetMapping("/exists/{id}")
	ResponseEntity<Boolean> exists(@PathVariable Long id) {
		boolean found = eventoServ.exist(id);
		if (found) {
			return new ResponseEntity<>(true, HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>(false, HttpStatus.NO_CONTENT);
		}
	}

	@GetMapping("/getbyid/{id}")
	ResponseEntity<EventoDTO> getById(@PathVariable Long id) {
		EventoDTO found = eventoServ.getById(id);
		if (found != null) {
			return new ResponseEntity<>(found, HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
		}
	}

}
