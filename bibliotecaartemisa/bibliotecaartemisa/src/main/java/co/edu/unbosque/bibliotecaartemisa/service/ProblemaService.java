package co.edu.unbosque.bibliotecaartemisa.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import co.edu.unbosque.bibliotecaartemisa.dto.ProblemaDTO;
import co.edu.unbosque.bibliotecaartemisa.entity.Problema;
import co.edu.unbosque.bibliotecaartemisa.repository.ProblemaRepository;

public class ProblemaService implements CRUDOperation<ProblemaDTO> {
	
	@Autowired
	private ProblemaRepository problemaRepo;
	@Autowired
	private ModelMapper modelMapper;
	@Override
	public int create(ProblemaDTO newData) {
		Problema entity = modelMapper.map(newData, Problema.class);
		if (titleExist(entity)) {
			return 1;
		} else {
			problemaRepo.save(entity);
			return 0;
		}
	}
	@Override
	public List<ProblemaDTO> getAll() {
		List<Problema> entityList = problemaRepo.findAll();
		List<ProblemaDTO> dtoList = new ArrayList<>();
		entityList.forEach((entity)->{
			ProblemaDTO dto = modelMapper.map(entity, ProblemaDTO.class);
			dtoList.add(dto);
		});
		return dtoList;
	}
	@Override
	public int deleteById(Long id) {
		Optional<Problema> found = problemaRepo.findById(id);
		if (found.isPresent()) {
			problemaRepo.delete(found.get());
			return 0;
		} else {
			return 1;
		}
	}
	@Override
	public int updateById(Long id, ProblemaDTO newData) {
		Optional<Problema> prevEntity = problemaRepo.findById(id);
		Optional<Problema> newEntity = problemaRepo.findByTitulo(newData.getTitulo());
		if (prevEntity.isPresent() && !newEntity.isPresent()) {
			Problema temp = prevEntity.get();
			temp.setTitulo(newData.getTitulo());
			temp.setTema(newData.getTema());
			temp.setDificultad(newData.getDificultad());
			temp.setJuez(newData.getJuez());
			temp.setUrlAcceso(newData.getUrlAcceso());
			problemaRepo.save(temp);
			return 0;
		} else {
			return 1;
		}
	}
	@Override
	public Long count() {
		return problemaRepo.count();
	}
	@Override
	public boolean exist(Long id) {
		return problemaRepo.existsById(id) ? true : false;
	}
	public boolean titleExist(Problema newProblema) {
		Optional<Problema> found = problemaRepo.findByTitulo(newProblema.getTitulo());
		if (found.isPresent()) {
			return true;
		} else {
			return false;
		}
	}
	
	

}
