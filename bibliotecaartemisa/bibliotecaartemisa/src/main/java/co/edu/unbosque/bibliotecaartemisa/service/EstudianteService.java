package co.edu.unbosque.bibliotecaartemisa.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import co.edu.unbosque.bibliotecaartemisa.dto.EstudianteDTO;
import co.edu.unbosque.bibliotecaartemisa.entity.Estudiante;
import co.edu.unbosque.bibliotecaartemisa.repository.EstudianteRepository;

@Service
public class EstudianteService implements CRUDOperation<EstudianteDTO> {
	
	@Autowired
	private EstudianteRepository estudianteRepo;
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public int create(EstudianteDTO newData) {
		Estudiante entity = modelMapper.map(newData, Estudiante.class);
		if (userNameExist(entity)) {
			return 1;
		} else {
			estudianteRepo.save(entity);
			return 0;			
		}
	}
	@Override
	public List<EstudianteDTO> getAll() {
		List<Estudiante> entityList = estudianteRepo.findAll();
		List<EstudianteDTO> dtoList = new ArrayList<>();
		
		entityList.forEach((entity)->{
			EstudianteDTO dto = modelMapper.map(entity, EstudianteDTO.class);
			dtoList.add(dto);
		});
		
		return dtoList;
	}
	@Override
	public int deleteById(Long id) {
		Optional<Estudiante> found = estudianteRepo.findById(id);
		if(found.isPresent()) {
			estudianteRepo.delete(found.get());
			return 0;
		} else {
			System.out.println("No se encontró usuario");
			return 1;
		}
	}
	@Override
	public int updateById(Long id, EstudianteDTO newData) {
		Optional<Estudiante> prevEntity = estudianteRepo.findById(id);
		Optional<Estudiante> newEntity = estudianteRepo.findByNombreUsuario(newData.getNombreUsuario());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			Estudiante temp = prevEntity.get();
			temp.setNombre(newData.getNombre());
			temp.setNombreUsuario(newData.getNombreUsuario());
			temp.setCarrera(newData.getCarrera());
			temp.setUniversidad(newData.getUniversidad());
			temp.setSemestre(newData.getSemestre());
			estudianteRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	
	@Override
	public Long count() {
		return estudianteRepo.count();
	}
	@Override
	public boolean exist(Long id) {
		return estudianteRepo.existsById(id) ? true : false;
	}
	public boolean userNameExist(Estudiante newUser) {
		Optional<Estudiante> found = estudianteRepo.findByNombreUsuario(newUser.getNombreUsuario());
		if (found.isPresent()) {
			return true;
		} else {
			return false;
		}
	}
	
	public int updatePasswordById(Long id, EstudianteDTO newData) {
		Optional<Estudiante> prevEntity = estudianteRepo.findById(id);
		Optional<Estudiante> newEntity = estudianteRepo.findByNombreUsuario(newData.getNombreUsuario());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			Estudiante temp = prevEntity.get();
			temp.setClave(newData.getClave());
			estudianteRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	
	public int updateImage(Long id, MultipartFile imagen) throws IOException {
		Estudiante prevEntity = modelMapper.map(estudianteRepo.findById(id), Estudiante.class);
		if (exist(id)) {
			prevEntity.setImagen(imagen.getBytes());
			estudianteRepo.save(prevEntity);
			return 0;
		} else {
			System.out.println("No se encontró usuario");
			return 1;
		}
	}
	
	public EstudianteDTO getById(Long id) {
		Optional<Estudiante> found = estudianteRepo.findById(id);
		if (found.isPresent()) {
			return modelMapper.map(found.get(), EstudianteDTO.class);
		} else {
			return null;
		}
	}
	
	public int validarInicioSesion(String nombreUsuario, String clave) {
		for (EstudianteDTO dto : getAll()) {
			if(dto.getNombreUsuario().equals(nombreUsuario)) {
				if (dto.getClave().equals(clave)) {
					return 0;
				}
			}
		}
		return 1;
	}
	

}
