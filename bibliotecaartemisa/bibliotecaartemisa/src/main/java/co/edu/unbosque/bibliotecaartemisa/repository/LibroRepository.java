package co.edu.unbosque.bibliotecaartemisa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.unbosque.bibliotecaartemisa.entity.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long> {
	
	public Optional<Libro> findByNombre(String nombre);
	
	public void deleteByNombre(String nombre);

}
