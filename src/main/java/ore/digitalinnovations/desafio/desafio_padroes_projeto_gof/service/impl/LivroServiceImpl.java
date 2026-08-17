package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service.impl;

import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.adapter.GoogleAPIBooksAdapter;
import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model.Livro;
import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.repository.LivroRepository;
import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service.GoogleAPIBooksService;
import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service.LivroService;
import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service.TraducaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementação da <b>Strategy</b> {@link LivroService}, responsável pelo
 * gerenciamento dos livros e pela coordenação dos serviços de consulta,
 * tradução e persistência.
 *
 * <p>Também atua como uma <b>Facade</b>, abstraindo a integração entre a
 * Google Books API, o serviço de tradução e o repositório de livros,
 * fornecendo uma interface simplificada para as operações relacionadas
 * aos livros.</p>
 *
 * <p>Como é anotada com {@link Service}, esta classe é gerenciada pelo
 * Spring e pode ser injetada em outras classes da aplicação.</p>
 */
@Service
public class LivroServiceImpl implements LivroService {

    private LivroRepository livroRepository;

    private GoogleAPIBooksService googleAPIBooksService;

    private TraducaoService traducaoService;

    private GoogleAPIBooksAdapter adapter;

    /**
     * Construtor responsável pela injeção das dependências utilizadas pelo serviço.
     *
     * @param livroRepository repositório responsável pela persistência dos livros
     * @param googleAPIBooksService serviço responsável pela consulta à Google Books API
     * @param traducaoService serviço responsável pela tradução dos dados dos livros
     * @param adapter adaptador responsável por converter a resposta da Google Books API
     *                para o modelo {@link Livro}
     */
    @Autowired
    public LivroServiceImpl(LivroRepository livroRepository, GoogleAPIBooksService googleAPIBooksService, TraducaoService traducaoService, GoogleAPIBooksAdapter adapter){
        this.livroRepository = livroRepository;
        this.googleAPIBooksService = googleAPIBooksService;
        this.traducaoService = traducaoService;
        this.adapter = adapter;

    }


    /**
     * Consulta um livro na Google Books API, adapta sua resposta para o modelo
     * {@link Livro}, garante que a URL da imagem utilize HTTPS, realiza a tradução
     * quando o idioma do livro não for português do Brasil e persiste o livro.
     *
     * @param titulo título utilizado para realizar a busca do livro
     * @return livro processado e armazenado no banco de dados
     */
    @Override
    public Livro armazenarLivro(String titulo) {
        // Consulta o livro na Google Books API e adapta a resposta para o modelo interno.
        Livro livro = adapter.adaptar(googleAPIBooksService.buscarTitulo(titulo));

        // Garante que a URL da imagem utilize HTTPS.
        livro.setUrlImagem(this.garantirHttps(livro.getUrlImagem()));

        // Traduz título e descrição quando o livro não estiver em português do Brasil.
        if (livro.getLingua() != null && !livro.getLingua().equals("pt-BR")){
            livro.setTitulo(traducaoService.traduzirTitulo(livro.getTitulo(), livro.getLingua()));
            livro.setDescricao(traducaoService.traduzirDescricao(livro.getDescricao(), livro.getLingua()));
        }
        livroRepository.save(livro);
        return livro;

    }


    /**
     * Busca todos os livros armazenados no banco de dados.
     *
     * @return coleção contendo todos os livros cadastrados
     */
    @Override
    public Iterable<Livro> buscarTodos() {
        return livroRepository.findAll();
    }

    /**
     * Busca um livro cadastrado a partir do seu título.
     *
     * @param titulo título do livro a ser buscado
     * @return livro correspondente ao título informado
     */
    @Override
    public Livro buscarPorTitulo(String titulo) {
        Optional<Livro> livro = livroRepository.findByTitulo(titulo);
        return livro.get();
    }

    /**
     * Atualiza os dados de um livro existente, preservando o identificador
     * associado ao registro encontrado no banco de dados.
     *
     * @param livro objeto contendo os novos dados do livro
     * @param id identificador do livro que será atualizado
     * @return livro atualizado ou {@code null} caso o livro não seja encontrado
     */
    @Override
    public Livro atualizarLivro(Livro livro, String id) {
        Optional<Livro> livroDB = livroRepository.findById(id);

        // Verifica se o livro existe antes de realizar a atualização.
        if (livroDB.isPresent()){
            livro.setId(livroDB.get().getId());
            return livroRepository.save(livro);
        }
        return null;
    }

    /**
     * Remove um livro do banco de dados a partir do seu identificador.
     *
     * @param id identificador do livro que será removido
     */
    @Override
    public void deletarLivro(String id) {
        livroRepository.deleteById(id);
    }

    /**
     * Garante que uma URL utilize o protocolo HTTPS quando ela estiver
     * originalmente utilizando HTTP.
     *
     * @param url URL que será verificada
     * @return URL utilizando HTTPS ou a própria URL caso não seja necessário alterá-la
     */
    private String garantirHttps(String url){
        return url != null && url.startsWith("http:") ? new StringBuilder(url).replace(0, 5, "https:").toString() : url;
    }

}
