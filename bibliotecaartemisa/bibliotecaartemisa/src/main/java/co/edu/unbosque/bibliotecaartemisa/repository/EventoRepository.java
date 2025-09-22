package co.edu.unbosque.bibliotecaartemisa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.unbosque.bibliotecaartemisa.entity.Evento;
import java.util.Optional;


public interface EventoRepository extends JpaRepository<Evento, Long> {

	public Optional<Evento> findByNombre(String nombre);
	
	public void deleteByNombre(String nombre);
}
