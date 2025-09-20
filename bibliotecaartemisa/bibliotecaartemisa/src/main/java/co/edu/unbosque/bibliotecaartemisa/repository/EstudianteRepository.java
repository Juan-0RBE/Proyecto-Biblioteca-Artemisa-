package co.edu.unbosque.bibliotecaartemisa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.unbosque.bibliotecaartemisa.entity.Estudiante;
import java.util.Optional;


public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

	public Optional<Estudiante> findByNombreUsuario(String nombreUsuario);
	
	public void deleteByCorreo(String correo);
}
