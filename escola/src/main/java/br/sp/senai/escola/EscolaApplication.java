package br.sp.senai.escola;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "API Rest - Escola", 
version = "1.0", description = "API de estudos do Senai", 
contact = @Contact(name = "Bitt", 
email = "bit@bitt.com.br", 
url = "https://xaxa.com.br/api")))
public class EscolaApplication {

	public static void main(String[] args) {
		SpringApplication.run(EscolaApplication.class, args);
	}

}
