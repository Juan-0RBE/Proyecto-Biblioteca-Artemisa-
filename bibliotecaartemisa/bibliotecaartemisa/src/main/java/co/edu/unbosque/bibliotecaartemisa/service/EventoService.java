package co.edu.unbosque.bibliotecaartemisa.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import co.edu.unbosque.bibliotecaartemisa.dto.EventoDTO;
import co.edu.unbosque.bibliotecaartemisa.entity.Evento;
import co.edu.unbosque.bibliotecaartemisa.repository.EventoRepository;

@Service
public class EventoService implements CRUDOperation<EventoDTO>{

	@Autowired
	private EventoRepository eventoRepo;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public int create(EventoDTO newData) {
		Evento entity = modelMapper.map(newData, Evento.class);
		if (nameExist(entity)) {
			return 1;
		} else {
//			eventoRepo.save(entity);
			return 0;
		}
	}
	@Override
	public List<EventoDTO> getAll() {
		List<Evento> entityList = eventoRepo.findAll();
		List<EventoDTO> dtoList = new ArrayList<>();
		
		entityList.forEach((entity)->{
			EventoDTO dto = modelMapper.map(entity, EventoDTO.class);
			dtoList.add(dto);
		});
		return dtoList;
	}
	@Override
	public int deleteById(Long id) {
		Optional<Evento> found = eventoRepo.findById(id);
		if (found.isPresent()) {
//			eventoRepo.delete(found.get());
			return 0;
		} else {
			System.out.println("No se encontró el evento");
			return 1;
		}
	}
	@Override
	public int updateById(Long id, EventoDTO newData) {
		Optional<Evento> prevEntity = eventoRepo.findById(id);
		Optional<Evento> newEntity = eventoRepo.findByNombre(newData.getNombre());
		if (prevEntity.isEmpty() && !newEntity.isPresent()) {
			Evento temp = prevEntity.get();
			temp.setNombre(newData.getNombre());
			temp.setDescripcion(newData.getDescripcion());
			temp.setFecha(newData.getFecha());
			eventoRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	
	@Override
	public Long count() {
		return eventoRepo.count();
	}
	@Override
	public boolean exist(Long id) {
		return eventoRepo.existsById(id) ? true : false;
	}
	
	public boolean nameExist(Evento newEvento) {
		Optional<Evento> found = eventoRepo.findByNombre(newEvento.getNombre());
		if (found.isPresent()) {
			return true;
		} else {
			return false;
		}
	}
	
	public EventoDTO getById(Long id) {
		Optional<Evento> found = eventoRepo.findById(id);
		if (found.isPresent()) {
			return modelMapper.map(found.get(), EventoDTO.class);
		} else {
			return null;
		}
	}
	
	
}
