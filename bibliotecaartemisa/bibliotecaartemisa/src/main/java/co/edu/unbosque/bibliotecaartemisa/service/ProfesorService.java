package co.edu.unbosque.bibliotecaartemisa.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import co.edu.unbosque.bibliotecaartemisa.dto.ProfesorDTO;
import co.edu.unbosque.bibliotecaartemisa.entity.Profesor;
import co.edu.unbosque.bibliotecaartemisa.repository.ProfesorRepository;

@Service
public class ProfesorService implements CRUDOperation<ProfesorDTO>{

	@Autowired
	private ProfesorRepository profesorRepo;
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public int create(ProfesorDTO newData) {
		Profesor entity = modelMapper.map(newData, Profesor.class);
		if (userNameExist(entity)) {
			return 1;
		} else {
			profesorRepo.save(entity);
			return 0;
		}
	}
	@Override
	public List<ProfesorDTO> getAll() {
		List<Profesor> entityList = profesorRepo.findAll();
		List<ProfesorDTO> dtoList = new ArrayList<>();
		
		entityList.forEach((entity)->{
			ProfesorDTO dto = modelMapper.map(entity, ProfesorDTO.class);
			dtoList.add(dto);
		});
		return dtoList;
	}
	@Override
	public int deleteById(Long id) {
		Optional<Profesor> found = profesorRepo.findById(id);
		if (found.isPresent()) {
			profesorRepo.delete(found.get());
			return 0;
		} else {
			System.out.println("No se encontró usuario");
			return 1;
		}
	}
	@Override
	public int updateById(Long id, ProfesorDTO newData) {
		Optional<Profesor> prevEntity = profesorRepo.findById(id);
		Optional<Profesor> newEntity = profesorRepo.findByNombreUsuario(newData.getNombreUsuario());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			Profesor temp = prevEntity.get();
			temp.setNombre(newData.getNombre());
			temp.setNombreUsuario(newData.getNombreUsuario());
			temp.setFacultad(newData.getFacultad());
			profesorRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	@Override
	public Long count() {
		return profesorRepo.count();
	}
	@Override
	public boolean exist(Long id) {
		return profesorRepo.existsById(id) ? true : false;
	}
	
	public boolean userNameExist(Profesor newUser) {
		Optional<Profesor> found = profesorRepo.findByNombreUsuario(newUser.getNombreUsuario());
		if (found.isPresent()) {
			return true;
		} else {
			return false;
		}
	}
	
	public int updatePasswordById(Long id, ProfesorDTO newData) {
		Optional<Profesor> prevEntity = profesorRepo.findById(id);
		Optional<Profesor> newEntity = profesorRepo.findByNombreUsuario(newData.getNombreUsuario());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			Profesor temp = prevEntity.get();
			temp.setClave(newData.getClave());
			profesorRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	
	public int updateImage(Long id, MultipartFile imagen) throws IOException {
		Profesor prevEntity = modelMapper.map(profesorRepo.findById(id), Profesor.class);
		if (exist(id)) {
			prevEntity.setImagen(imagen.getBytes());
			profesorRepo.save(prevEntity);
			return 0;
		} else {
			System.out.println("No se encontró usuario");
			return 1;
		}
	}
	
	public ProfesorDTO getById(Long id) {
		Optional<Profesor> found = profesorRepo.findById(id);
		if (found.isPresent()) {
			return modelMapper.map(found.get(), ProfesorDTO.class);
		} else {
			return null;
		}
	}
	
	public int validarInicioSesion(String nombreUsuario, String clave) {
		for (ProfesorDTO dto : getAll()) {
			if(dto.getNombreUsuario().equals(nombreUsuario)) {
				if (dto.getClave().equals(clave)) {
					return 0;
				}
			}
		}
		return 1;
	}


}
