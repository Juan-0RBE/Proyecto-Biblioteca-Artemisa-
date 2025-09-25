package co.edu.unbosque.bibliotecaartemisa.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.edu.unbosque.bibliotecaartemisa.dto.ProblemaDTO;
import co.edu.unbosque.bibliotecaartemisa.service.ProblemaService;

@RestController
@CrossOrigin(origins = { "*" })
@RequestMapping(path = { "/problema" })
public class ProblemaController {

	@Autowired
	private ProblemaService probServ;

	@PostMapping(path = "/createjson", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<String> createNewWithJSON(@RequestBody ProblemaDTO newProblema) {
		int status = probServ.create(newProblema);

		if (status == 0) {
			return new ResponseEntity<>("{Problema valioso creado exitosamente}", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<>("{Error creando Problema, tal vez existe uno con su titulo ya}",
					HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@PostMapping("/crear")
	public ResponseEntity<String> crear(@RequestParam String titulo, int dificultad, String tema, String juez,
			String urlAcceso) {
		ProblemaDTO newEvento = new ProblemaDTO(titulo, dificultad, tema, juez, urlAcceso);
		int status = probServ.create(newEvento);
		if (status == 0) {
			return new ResponseEntity<>("Problema creado exitosamente", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("Titulo de Problema ya existe", HttpStatus.valueOf(409));
		} else {
			return new ResponseEntity<>("Error al crear el Problema", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@PutMapping("actualizar/informacion")
	public ResponseEntity<String> actualizar(@RequestParam Long id, String titulo, int dificultad, String tema,
			String juez, String urlAcceso) {
		ProblemaDTO newData = new ProblemaDTO();
		newData.setTitulo(titulo);
		newData.setDificultad(dificultad);
		newData.setTema(tema);
		newData.setJuez(juez);
		newData.setUrlAcceso(urlAcceso);
		int status = probServ.updateById(id, newData);
		if (status == 0) {
			return new ResponseEntity<>("Problema actualizado con exito", HttpStatus.valueOf(200));
		} else {
			return new ResponseEntity<>("Error al actualizar el Problema", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@DeleteMapping("/eliminar")
	public ResponseEntity<String> eliminar(@RequestParam Long id) {
		int status = probServ.deleteById(id);
		if (status == 0) {
			return new ResponseEntity<>("Problema eliminado con exito", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("Problema no encontrado", HttpStatus.valueOf(404));

		} else {
			return new ResponseEntity<>("Error al eliminar el Problema", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@GetMapping("/obtener/lista")
	public ResponseEntity<List<ProblemaDTO>> obtenerListaLibro() {
		List<ProblemaDTO> dtoList = probServ.getAll();
		return new ResponseEntity<List<ProblemaDTO>>(dtoList, HttpStatus.valueOf(202));
	}

}
