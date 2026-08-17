package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.adapter;

import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model.Livro;
import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model.dto.GoogleAPIBooksResponse;
import org.springframework.stereotype.Component;


import java.util.ArrayList;
import java.util.List;

/**
 * Implementação do padrão <b>Adapter</b>, responsável por adaptar os dados
 * retornados pela <b>Google Books API</b> para o modelo interno
 * {@link Livro}.
 *
 * <p>O adapter desacopla a estrutura do DTO {@link GoogleAPIBooksResponse}
 * da entidade utilizada pela aplicação, permitindo que o restante do sistema
 * trabalhe diretamente com o modelo {@link Livro}.</p>
 *
 * @author PedroAmaralMa
 */
@Component
public class GoogleAPIBooksAdapter {

    /**
     * Converte a resposta da Google Books API em um objeto {@link Livro}
     * utilizado internamente pela aplicação.
     *
     * <p>Os dados bibliográficos são extraídos da resposta e mapeados para
     * os respectivos atributos do livro.</p>
     *
     * @param response resposta recebida da Google Books API
     * @return objeto {@link Livro} preenchido com os dados da resposta
     */
    public Livro adaptar(GoogleAPIBooksResponse response){
        Livro livro = new Livro();
        // Obtém o primeiro livro retornado pela API.
        GoogleAPIBooksResponse.Items items = response.getItems().getFirst();
        livro.setId(items.getId());
        livro.setTitulo(items.getVolumeInfo().getTitle());
        livro.setDescricao(items.getVolumeInfo().getDescription());
        livro.setPublicadora(items.getVolumeInfo().getPublisher());
        livro.setDataPublicacao(items.getVolumeInfo().getPublishedDate());

        // Garante uma lista vazia caso a API não informe os autores.
        List<String> autores = items.getVolumeInfo().getAuthors();
        livro.setAutores(autores == null ? new ArrayList<>() : autores);

        // Obtém a URL da capa, caso a API tenha retornado as informações da imagem.
        livro.setUrlImagem(
                items.getVolumeInfo().getImageLinks() == null ?
                null :
                items.getVolumeInfo().getImageLinks().getThumbnail());

        // Obtém o idioma original para determinar se será necessária a tradução.
        String lingua = items.getVolumeInfo().getLanguage();
        livro.setLingua(lingua == null ? "en" : lingua);

        return livro;

    }
}
