package co.edu.unbosque.bibliotecaartemisa;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class BibliotecaartemisaApplication {

	public static void main(String[] args) {
		SpringApplication.run(BibliotecaartemisaApplication.class, args);
	}
	
	@Bean
	public ModelMapper getModelMapper() {
		return new ModelMapper();
	}

}
