package co.edu.unbosque.bibliotecaartemisa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.unbosque.bibliotecaartemisa.entity.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long>{

	public Optional<Profesor> findByNombreUsuario(String nombreUsuario);
	
	public void deleteByCorreo(String correo);
}
