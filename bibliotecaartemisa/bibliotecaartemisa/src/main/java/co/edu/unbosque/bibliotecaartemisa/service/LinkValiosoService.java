package co.edu.unbosque.bibliotecaartemisa.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import co.edu.unbosque.bibliotecaartemisa.dto.LinkValiosoDTO;
import co.edu.unbosque.bibliotecaartemisa.entity.LinkValioso;
import co.edu.unbosque.bibliotecaartemisa.repository.LinkValiosoRepository;

@Service
public class LinkValiosoService implements CRUDOperation<LinkValiosoDTO>{
	
	@Autowired
	private LinkValiosoRepository linkRepo;
	@Autowired
	private ModelMapper modelMapper;
	@Override
	public int create(LinkValiosoDTO newData) {
		LinkValioso entity = modelMapper.map(newData, LinkValioso.class);
		if (nameExist(entity)) {
			return 1;
		} else {
			linkRepo.save(entity);
			return 0;
		}
	}
	
	public int createWithLink(String nombre, String descripcion, String linkAcceso, MultipartFile imagen) throws IOException {
		LinkValioso entity = new LinkValioso(nombre, descripcion, linkAcceso, imagen.getBytes());
		if (nameExist(entity)) {
			return 1;
		} else {
			linkRepo.save(entity);
			return 0;
		}
	}
	
	@Override
	public List<LinkValiosoDTO> getAll() {
		List<LinkValioso> entityList = linkRepo.findAll();
		List<LinkValiosoDTO> dtoList = new ArrayList<>();
		
		entityList.forEach((entity)->{
			LinkValiosoDTO dto = modelMapper.map(entity, LinkValiosoDTO.class);
			dtoList.add(dto);
		});
		
		return dtoList;
	}
	@Override
	public int deleteById(Long id) {
		Optional<LinkValioso> found = linkRepo.findById(id);
		if (found.isPresent()) {
			linkRepo.delete(found.get());
			return 0;
		} else {
			System.out.println("No se encontró el link valioso");
			return 1;
		}
	}
	@Override
	public int updateById(Long id, LinkValiosoDTO newData) {
		Optional<LinkValioso> prevEntity = linkRepo.findById(id);
		Optional<LinkValioso> newEntity = linkRepo.findByNombre(newData.getNombre());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			LinkValioso temp = prevEntity.get();
			temp.setNombre(newData.getNombre());
			temp.setDescripcion(newData.getDescripcion());
			temp.setLinkAcceso(newData.getLinkAcceso());
			linkRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	@Override
	public Long count() {
		return linkRepo.count();
	}
	@Override
	public boolean exist(Long id) {
		return linkRepo.existsById(id) ? true : false;
	}
	public boolean nameExist(LinkValioso newLinkValioso) {
		Optional<LinkValioso> found = linkRepo.findByNombre(newLinkValioso.getNombre());
		if (found.isPresent()) {
			return true;
		} else {
			return false;
		}
	}
	public int updateImage(Long id, MultipartFile imagen) throws IOException {
		LinkValioso prevEntity = modelMapper.map(linkRepo.findById(id), LinkValioso.class);
		if (exist(id)) {
			prevEntity.setImagen(imagen.getBytes());
			linkRepo.save(prevEntity);
			return 0;
		} else {
			System.out.println("No se encontró el link valioso");
			return 1;
		}
	}
	
	public LinkValiosoDTO getById(Long id) {
		Optional<LinkValioso> found = linkRepo.findById(id);
		if (found.isPresent()) {
			return modelMapper.map(found.get(), LinkValiosoDTO.class);
		} else {
			return null;
		}
	}
	
}
