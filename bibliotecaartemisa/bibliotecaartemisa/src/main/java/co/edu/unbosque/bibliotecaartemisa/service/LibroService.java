package co.edu.unbosque.bibliotecaartemisa.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import co.edu.unbosque.bibliotecaartemisa.dto.LibroDTO;
import co.edu.unbosque.bibliotecaartemisa.entity.Libro;
import co.edu.unbosque.bibliotecaartemisa.repository.LibroRepository;

@Service
public class LibroService implements CRUDOperation<LibroDTO>{
	
	@Autowired
	private LibroRepository libroRepo;
	@Autowired
	private ModelMapper modelMapper;
	@Override
	public int create(LibroDTO newData) {
		Libro entity = modelMapper.map(newData, Libro.class);
		if (nameExist(entity)) {
			return 1;
		} else {
			libroRepo.save(entity);
			return 0;
		}
	}
	
	public int createBook(String nombre, String descripcion, MultipartFile imagen, MultipartFile archivoPDF) throws IOException {
		Libro entity = new Libro(nombre, descripcion, imagen.getBytes(), archivoPDF.getBytes());
		libroRepo.save(entity);
		return 0;
	}
	
	@Override
	public List<LibroDTO> getAll() {
		List<Libro> entityList = libroRepo.findAll();
		List<LibroDTO> dtoList = new ArrayList<>();
		
		entityList.forEach((entity)->{
			LibroDTO dto = modelMapper.map(entity, LibroDTO.class);
			dtoList.add(dto);
		});
		
		return dtoList;
	}
	@Override
	public int deleteById(Long id) {
		Optional<Libro> found = libroRepo.findById(id);
		if (found.isPresent()) {
			libroRepo.delete(found.get());
			return 0;
		} else {
			System.out.println("No se encontró el libro");
			return 1;
		}
	}
	@Override
	public int updateById(Long id, LibroDTO newData) {
		Optional<Libro> prevEntity = libroRepo.findById(id);
		Optional<Libro> newEntity = libroRepo.findByNombre(newData.getNombre());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			Libro temp = prevEntity.get();
			temp.setNombre(newData.getNombre());
			temp.setDescripcion(newData.getDescripcion());
			libroRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	@Override
	public Long count() {
		return libroRepo.count();
	}
	@Override
	public boolean exist(Long id) {
		return libroRepo.existsById(id) ? true : false;
	}
	public boolean nameExist(Libro newLibro) {
		Optional<Libro> found = libroRepo.findByNombre(newLibro.getNombre());
		if (found.isPresent()) {
			return true;
		} else {
			return false;
		}
	}
	
	public int updateImage(Long id, MultipartFile imagen) throws IOException {
		Libro prevEntity = modelMapper.map(libroRepo.findById(id), Libro.class);
		if (exist(id)) {
			prevEntity.setImgPortada(imagen.getBytes());
			libroRepo.save(prevEntity);
			return 0;
		} else {
			System.out.println("No se encontró el libro");
			return 1;
		}
	}
	
	public LibroDTO getById(Long id) {
		Optional<Libro> found = libroRepo.findById(id);
		if (found.isPresent()) {
			return modelMapper.map(found.get(), LibroDTO.class);
		} else {
			return null;
		}
	}
	
	

}
