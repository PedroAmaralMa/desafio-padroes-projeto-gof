package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

/**
 * Entidade que representa um livro cadastrado na aplicação.
 *
 * <p>Armazena informações obtidas a partir da Google Books API, como título,
 * descrição, autores, publicadora, data de publicação e imagem da capa.</p>
 *
 * <p>O atributo {@code lingua} é utilizado internamente para identificar o
 * idioma original do livro e auxiliar no processo de tradução.</p>
 *
 * @author PedroAmaralMa
 */
@Entity
public class Livro {
    @Id
    private String id;

    @NotBlank
    private String titulo;

    @Lob
    private String descricao;

    private List<String> autores;

    private String publicadora;

    private String dataPublicacao;

    private String urlImagem;

    /**
     * Idioma original do livro, utilizado no processo de tradução.
     *
     * <p>É ignorado na serialização JSON por não ser necessário para a
     * apresentação dos dados ao usuário.</p>
     */
    @JsonIgnore
    private String lingua;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<String> getAutores() {
        return autores;
    }

    public void setAutores(List<String> autores) {
        this.autores = autores;
    }

    public String getPublicadora() {
        return publicadora;
    }

    public void setPublicadora(String publicadora) {
        this.publicadora = publicadora;
    }

    public String getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(String dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public String getUrlImagem() {
        return urlImagem;
    }

    public void setUrlImagem(String urlImagem) {
        this.urlImagem = urlImagem;
    }

    public String getLingua() {
        return lingua;
    }

    public void setLingua(String lingua) {
        this.lingua = lingua;
    }
}
