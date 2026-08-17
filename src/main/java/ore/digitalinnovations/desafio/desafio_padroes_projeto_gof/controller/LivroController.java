package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.controller;

import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model.Livro;
import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Esse {@link RestController} representa a <b>Facade</b> da aplicação,
 * fornecendo uma interface REST simples para as operações relacionadas
 * aos livros.
 *
 * <p>O controller abstrai a complexidade das operações realizadas pelo
 * {@link LivroService}, como consulta à Google Books API, tradução,
 * adaptação dos dados e persistência no banco de dados.</p>
 *
 * @author PedroAmaralMa
 */
@RestController
@RequestMapping("livros")
public class LivroController {


    private LivroService livroService;

    /**
     * Construtor responsável pela injeção do {@link LivroService}, utilizado
     * pelo controller para delegar as operações relacionadas aos livros.
     *
     * @param livroService serviço responsável pelas operações de gerenciamento
     *                     dos livros
     */
    @Autowired
    public LivroController(LivroService livroService){
        this.livroService = livroService;
    }

    /**
     * Retorna todos os livros cadastrados.
     *
     * @return resposta HTTP contendo a lista de livros
     */
    @GetMapping
    public ResponseEntity<Iterable<Livro>> buscarTodos(){
        return ResponseEntity.ok(livroService.buscarTodos());
    }


    /**
     * Busca um livro cadastrado a partir do seu título.
     *
     * @param titulo título do livro que será pesquisado
     * @return resposta HTTP contendo o livro encontrado
     */
    @GetMapping("/{titulo}")
    public ResponseEntity<Livro> buscarPorTitulo(@PathVariable("titulo") String titulo){
        return ResponseEntity.ok(livroService.buscarPorTitulo(titulo));
    }

    /**
     * Consulta e armazena um livro a partir do título informado.
     *
     * <p>A operação é delegada ao {@link LivroService}, que realiza o
     * processamento necessário, incluindo consulta à API externa e
     * persistência do livro.</p>
     *
     * @param titulo título utilizado para buscar o livro
     * @return resposta HTTP contendo o livro armazenado
     */
    @PostMapping
    public ResponseEntity<Livro> armazenar(@RequestBody String titulo){
        return ResponseEntity.ok(livroService.armazenarLivro(titulo));
    }



    /**
     * Atualiza os dados de um livro existente.
     *
     * @param id identificador do livro que será atualizado
     * @param livro objeto contendo os novos dados do livro
     * @return resposta HTTP contendo o livro atualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable("id") String id, @RequestBody Livro livro){
        return ResponseEntity.ok(livroService.atualizarLivro(livro, id));
    }

    /**
     * Remove um livro cadastrado a partir do seu identificador.
     *
     * @param id identificador do livro que será removido
     * @return resposta HTTP indicando a conclusão da operação
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id){
        livroService.deletarLivro(id);
        return ResponseEntity.ok().build();
    }


}
