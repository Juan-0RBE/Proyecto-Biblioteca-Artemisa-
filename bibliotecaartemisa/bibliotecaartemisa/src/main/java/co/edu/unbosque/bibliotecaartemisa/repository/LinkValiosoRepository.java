package co.edu.unbosque.bibliotecaartemisa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.unbosque.bibliotecaartemisa.entity.LinkValioso;

public interface LinkValiosoRepository extends JpaRepository<LinkValioso, Long> {

	public Optional<LinkValioso> findByNombre(String nombre);
	
	public void deleteByNombre(String nombre);
	
}
