package co.edu.unbosque.bibliotecaartemisa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.unbosque.bibliotecaartemisa.entity.Administrador;
import java.util.Optional;


public interface AdministradorRepository extends JpaRepository<Administrador, Long>{

	public Optional<Administrador> findByNombreUsuario(String nombreUsuario);
	
	public void deleteByCorreo(String correo);
}
