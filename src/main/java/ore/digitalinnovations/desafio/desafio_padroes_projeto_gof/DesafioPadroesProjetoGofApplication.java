package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Classe principal responsável por inicializar a aplicação Spring Boot.
 *
 * <p>O projeto utiliza Spring Data JPA para persistência, Spring Web para
 * disponibilização da API REST e OpenFeign para integração com APIs externas,
 * como a Google Books API e a MyMemory API.</p>
 *
 * <p>A documentação e visualização dos endpoints da API são disponibilizadas
 * por meio do <b>OpenAPI/Swagger</b>.</p>
 *
 * <p>A aplicação utiliza o <b>Java-dotenv</b> para carregar variáveis de
 * ambiente, permitindo configurar informações sensíveis, como a chave de
 * acesso à Google Books API, sem armazená-las diretamente no código-fonte.</p>
 *
 * @author PedroAmaralMa
 */
@EnableFeignClients
@SpringBootApplication
public class DesafioPadroesProjetoGofApplication {

	/**
	 * Carrega as variáveis de ambiente da aplicação e inicializa o contexto
	 * do Spring Boot.
	 *
	 * @param args argumentos de linha de comando recebidos pela aplicação
	 */
	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.load();
		dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));
		SpringApplication.run(DesafioPadroesProjetoGofApplication.class, args);
	}

}
