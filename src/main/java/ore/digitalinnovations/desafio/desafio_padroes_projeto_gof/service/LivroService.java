package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service;


import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model.Livro;

/**
 * Interface que define o padrão <b>Strategy</b> no domínio de livros.
 * Permite que diferentes implementações forneçam as operações relacionadas
 * ao gerenciamento de livros.
 *
 * <p>A implementação também pode ser utilizada como uma interface de alto
 * nível para abstrair as operações realizadas sobre os livros.</p>
 *
 * @author PedroAmaralMa
 */
public interface LivroService {


    /**
     * Consulta, processa e armazena um livro a partir do título informado.
     *
     * @param titulo título utilizado para buscar o livro
     * @return livro processado e armazenado
     */
    Livro armazenarLivro(String titulo);

    /**
     * Busca todos os livros cadastrados.
     *
     * @return coleção contendo os livros cadastrados
     */
    Iterable<Livro> buscarTodos();

    /**
     * Busca um livro cadastrado pelo seu título.
     *
     * @param titulo título do livro a ser buscado
     * @return livro correspondente ao título informado
     */
    Livro buscarPorTitulo(String titulo);

    /**
     * Atualiza os dados de um livro já cadastrado.
     *
     * @param livro objeto contendo os novos dados do livro
     * @param id identificador do livro a ser atualizado
     * @return livro atualizado ou {@code null} caso o livro não seja encontrado
     */
    Livro atualizarLivro(Livro livro, String id);

    /**
     * Remove um livro cadastrado pelo seu identificador.
     *
     * @param id identificador do livro a ser removido
     */
    void deletarLivro(String id);
}
