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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import co.edu.unbosque.bibliotecaartemisa.dto.LibroDTO;
import co.edu.unbosque.bibliotecaartemisa.service.LibroService;

@RestController
@CrossOrigin(origins = { "*" })
@RequestMapping(path = { "/libro" })

public class LibroController {

	@Autowired
	private LibroService libroServ;

	@PostMapping(value = "/crear", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> crear(@RequestParam String nombre, String descripcion,
			@RequestParam MultipartFile imagen, @RequestParam 	MultipartFile archivoPDF) {
		try {
			int status = libroServ.createBook(nombre, descripcion, imagen, archivoPDF);
			if (status == 0) {
				return new ResponseEntity<String>("Libro creado con éxito", HttpStatus.ACCEPTED);
			} else {
				return new ResponseEntity<String>("Error al crear el libro", HttpStatus.NOT_ACCEPTABLE);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new ResponseEntity<String>("Error al procesar el archivo", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@PutMapping("/actualizar/informacion")
	public ResponseEntity<String> putMethodName(@RequestParam Long id, String nombre, String descripcion) {
		LibroDTO newData = new LibroDTO();
		newData.setNombre(nombre);
		newData.setDescripcion(descripcion);
		int status = libroServ.updateById(id, newData);
		if (status == 0) {
			return new ResponseEntity<>("Usuario actualizado con exito", HttpStatus.valueOf(200));
		} else {
			return new ResponseEntity<>("Error al eliminar el estudiante", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@DeleteMapping("/eliminar")
	public ResponseEntity<String> eliminar(@RequestParam Long id) {
		int status = libroServ.deleteById(id);
		if (status == 0) {
			return new ResponseEntity<>("Libro eliminado con exito", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("Libro no encontrado", HttpStatus.valueOf(404));

		} else {
			return new ResponseEntity<>("Error al eliminar el libro", HttpStatus.NOT_ACCEPTABLE);
		}
	}

	@GetMapping("/obtener/lista")
	public ResponseEntity<List<LibroDTO>> obtenerListaLibro() {
		List<LibroDTO> dtoList = libroServ.getAll();
		return new ResponseEntity<List<LibroDTO>>(dtoList, HttpStatus.valueOf(202));
	}

	@GetMapping("/obtener/cantidad")
	public ResponseEntity<Long> obtenerCantidadLibro() {
		Long cantidad = libroServ.count();
		return new ResponseEntity<Long>(cantidad, HttpStatus.valueOf(202));
	}

	@GetMapping("/obtener/PDF")
	public ResponseEntity<byte[]> obtenerPDF(@RequestParam Long id) {
		LibroDTO libro = libroServ.getById(id);

		if (libro == null) {
			return new ResponseEntity<byte[]>(HttpStatus.NOT_FOUND);
		}
		byte[] pdf = libro.getArchivoPDF();

		if (pdf == null || pdf.length == 0) {
			return new ResponseEntity<byte[]>(HttpStatus.NO_CONTENT);
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_PDF);

		return new ResponseEntity<byte[]>(pdf, headers, HttpStatus.ACCEPTED);
	}

}
