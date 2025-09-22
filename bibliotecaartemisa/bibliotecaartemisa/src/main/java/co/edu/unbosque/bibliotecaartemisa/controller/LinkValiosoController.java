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

import co.edu.unbosque.bibliotecaartemisa.dto.LinkValiosoDTO;
import co.edu.unbosque.bibliotecaartemisa.service.LinkValiosoService;

@RestController
@CrossOrigin(origins = { "*" })
@RequestMapping(path = { "/linkValioso" })
public class LinkValiosoController {
	
	@Autowired
	private LinkValiosoService linkServ;
	
	@PostMapping(path = "/createjson", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<String> createNewWithJSON(@RequestBody LinkValiosoDTO newUser) {
		int status = linkServ.create(newUser);

		if (status == 0) {
			return new ResponseEntity<>("{Link valioso creado exitosamente}", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<>("{Error creando linkValioso, tal vez existe uno con su nombre ya}",
					HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@PostMapping(value = "/crear", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> crear(@RequestParam String nombre, @RequestParam String desrcipcion, @RequestParam String linkAcceso, @RequestParam MultipartFile imagen) {
		try {
			int status = linkServ.createWithLink(nombre, desrcipcion, linkAcceso, imagen);
			if (status == 0) {
				return new ResponseEntity<String>("Libro creado con éxito", HttpStatus.ACCEPTED);
			} else {
				return new ResponseEntity<String>("Error al crear el link Valioso", HttpStatus.NOT_ACCEPTABLE);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new ResponseEntity<String>("Error al procesar el archivo", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("actualizar/informacion")
	public ResponseEntity<String> actualizar(@RequestParam Long id, String nombre, String descripcion, String linkAcceso) {
		LinkValiosoDTO newData = new LinkValiosoDTO();
		newData.setNombre(nombre);
		newData.setDescripcion(descripcion);
		newData.setLinkAcceso(linkAcceso);
		int status = linkServ.updateById(id, newData);
		if (status == 0) {
			return new ResponseEntity<>("Link Valioso actualizado con exito", HttpStatus.valueOf(200));
		} else {
			return new ResponseEntity<>("Error al actualizar el link valioso", HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@DeleteMapping("/eliminar")
	public ResponseEntity<String> eliminar(@RequestParam Long id){
		int status = linkServ.deleteById(id);
		if (status == 0) {
			return new ResponseEntity<>("Link Valioso eliminado con exito", HttpStatus.CREATED);
		} else if (status == 1) {
			return new ResponseEntity<>("Link Valioso no encontrado", HttpStatus.valueOf(404));

		} else {
			return new ResponseEntity<>("Error al eliminar el Link Valioso", HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@GetMapping("/obtener/lista")
	public ResponseEntity<List<LinkValiosoDTO>> obtenerListaLibro() {
		List<LinkValiosoDTO> dtoList = linkServ.getAll();
		return new ResponseEntity<List<LinkValiosoDTO>>(dtoList, HttpStatus.valueOf(202));
	}

	@GetMapping("/obtener/cantidad")
	public ResponseEntity<Long> obtenerCantidadLibro() {
		Long cantidad = linkServ.count();
		return new ResponseEntity<Long>(cantidad, HttpStatus.valueOf(202));
	}
	
	@GetMapping("/exists/{id}")
	ResponseEntity<Boolean> exists(@PathVariable Long id) {
		boolean found = linkServ.exist(id);
		if (found) {
			return new ResponseEntity<>(true, HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>(false, HttpStatus.NO_CONTENT);
		}
	}

	@GetMapping("/getbyid/{id}")
	ResponseEntity<LinkValiosoDTO> getById(@PathVariable Long id) {
		LinkValiosoDTO found = linkServ.getById(id);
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
			int status = linkServ.updateImage(id, imagen);

			if (status == 0) {
				return new ResponseEntity<String>("Imagen actualizada con éxito", HttpStatus.OK);
			} else if (status == 1) {
				return new ResponseEntity<String>("Link Valioso no encontrado", HttpStatus.NOT_FOUND);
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
		LinkValiosoDTO linkValioso = linkServ.getById(id);

		if (linkValioso == null) {
			return new ResponseEntity<byte[]>(HttpStatus.NOT_FOUND);
		}

		byte[] image = linkValioso.getImagen();

		if (image == null || image.length == 0) {
			return new ResponseEntity<byte[]>(HttpStatus.NO_CONTENT);
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.IMAGE_JPEG);

		return new ResponseEntity<byte[]>(image, headers, HttpStatus.OK);
	}

}
