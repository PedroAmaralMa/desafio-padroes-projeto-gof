package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service;

/**
 * Interface que define o serviço de <b>Strategy</b> responsável pelas
 * operações de tradução dos dados dos livros.
 *
 * <p>Permite abstrair a implementação utilizada para realizar as traduções,
 * mantendo o restante da aplicação independente da API de tradução.</p>
 *
 * @author PedroAmaralMa
 */
public interface TraducaoService {

    /**
     * Traduz o título de um livro a partir do idioma original informado.
     *
     * @param titulo título que será traduzido
     * @param linguaOriginal idioma original do título
     * @return título traduzido
     */
    String traduzirTitulo(String titulo, String linguaOriginal);

    /**
     * Traduz a descrição de um livro a partir do idioma original informado.
     *
     * @param descricao descrição que será traduzida
     * @param linguaOriginal idioma original da descrição
     * @return descrição traduzida
     */
    String traduzirDescricao(String descricao,String linguaOriginal);
}
