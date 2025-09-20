package co.edu.unbosque.bibliotecaartemisa.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import co.edu.unbosque.bibliotecaartemisa.dto.AdministradorDTO;
import co.edu.unbosque.bibliotecaartemisa.entity.Administrador;
import co.edu.unbosque.bibliotecaartemisa.repository.AdministradorRepository;

@Service
public class AdministradorService implements CRUDOperation<AdministradorDTO> {

	@Autowired
	private AdministradorRepository adminRepo;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public int create(AdministradorDTO newData) {
		Administrador entity = modelMapper.map(newData, Administrador.class);
		if (userNameExist(entity)) {
			return 1;
		} else {
			adminRepo.save(entity);
			return 0;			
		}
	}

	@Override
	public List<AdministradorDTO> getAll() {
		List<Administrador> entityList = adminRepo.findAll();
		List<AdministradorDTO> dtoList = new ArrayList<>();
		
		entityList.forEach((entity)->{
			AdministradorDTO dto = modelMapper.map(entity, AdministradorDTO.class);
			dtoList.add(dto);
		});
		return dtoList;
	}

	@Override
	public int deleteById(Long id) {
		Optional<Administrador> found = adminRepo.findById(id);
		if(found.isPresent()) {
			adminRepo.delete(found.get());
			return 0;
		} else {
			System.out.println("No se encontró usuario");
			return 1;
		}
	}

	@Override
	public int updateById(Long id, AdministradorDTO newData) {
		Optional<Administrador> prevEntity = adminRepo.findById(id);
		Optional<Administrador> newEntity = adminRepo.findByNombreUsuario(newData.getNombreUsuario());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			Administrador temp = prevEntity.get();
			temp.setNombre(newData.getNombre());
			temp.setNombreUsuario(newData.getNombreUsuario());
			temp.setCargo(newData.getCargo());
			adminRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	
	@Override
	public Long count() {
		return adminRepo.count();
	}

	@Override
	public boolean exist(Long id) {
		return adminRepo.existsById(id) ? true : false;
	}
	
	public boolean userNameExist(Administrador newUser) {
		Optional<Administrador> found = adminRepo.findByNombreUsuario(newUser.getNombreUsuario());
		if (found.isPresent()) {
			return true;
		} else {
			return false;
		}
	}

	public int updatePasswordById(Long id, AdministradorDTO newData) {
		Optional<Administrador> prevEntity = adminRepo.findById(id);
		Optional<Administrador> newEntity = adminRepo.findByNombreUsuario(newData.getNombreUsuario());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			Administrador temp = prevEntity.get();
			temp.setClave(newData.getClave());
			adminRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	
	public int updateImage(Long id, MultipartFile imagen) throws IOException {
		Administrador prevEntity = modelMapper.map(adminRepo.findById(id), Administrador.class);
		if (exist(id)) {
			prevEntity.setImagen(imagen.getBytes());
			adminRepo.save(prevEntity);
			return 0;
		} else {
			System.out.println("No se encontró usuario");
			return 1;
		}
	}
	
	public AdministradorDTO getById(Long id) {
		Optional<Administrador> found = adminRepo.findById(id);
		if (found.isPresent()) {
			return modelMapper.map(found.get(), AdministradorDTO.class);
		} else {
			return null;
		}
	}
	
	public int validarInicioSesion(String nombreUsuario, String clave) {
		for (AdministradorDTO dto : getAll()) {
			if(dto.getNombreUsuario().equals(nombreUsuario)) {
				if (dto.getClave().equals(clave)) {
					return 0;
				}
			}
		}
		return 1;
	}

}
