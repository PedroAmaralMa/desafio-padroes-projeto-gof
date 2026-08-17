package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.repository;

import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model.Livro;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositório responsável pelo acesso e persistência dos dados de
 * {@link Livro} no banco de dados.
 *
 * <p>Estende {@link CrudRepository}, disponibilizando operações básicas
 * de criação, consulta, atualização e exclusão de livros.</p>
 *
 * @author PedroAmaralMa
 */
@Repository
public interface LivroRepository extends CrudRepository<Livro, String> {

    /**
     * Busca um livro cadastrado a partir do seu título.
     *
     * @param titulo título do livro a ser pesquisado
     * @return {@link Optional} contendo o livro encontrado ou vazio caso
     *         nenhum livro corresponda ao título informado
     */
    Optional<Livro> findByTitulo(String titulo);
}
