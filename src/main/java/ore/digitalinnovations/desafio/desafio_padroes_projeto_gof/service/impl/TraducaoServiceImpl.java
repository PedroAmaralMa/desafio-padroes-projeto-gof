package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service.impl;

import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service.MyMemoryAPIService;
import ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.service.TraducaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementação da <b>Strategy</b> {@link TraducaoService}, responsável por
 * realizar a tradução dos títulos e descrições dos livros.
 *
 * <p>Utiliza a {@link MyMemoryAPIService} para realizar as traduções e
 * converter os textos para o português do Brasil.</p>
 *
 * <p>Para descrições maiores que 500 caracteres, o texto é dividido em
 * trechos menores antes de ser enviado à API, buscando preservar a
 * separação entre frases.</p>
 *
 * @author PedroAmaralMa
 */
@Service
public class TraducaoServiceImpl implements TraducaoService {
    private static final String LINGUA_TRADUCAO = "pt-BR";

    private MyMemoryAPIService myMemoryAPIService;

    /**
     * Construtor responsável pela injeção do serviço de comunicação com a
     * MyMemory API.
     *
     * @param myMemoryAPIService serviço utilizado para realizar as traduções
     */
    @Autowired
    public TraducaoServiceImpl(MyMemoryAPIService myMemoryAPIService){
        this.myMemoryAPIService = myMemoryAPIService;
    }


    /**
     * Traduz o título informado para português do Brasil utilizando a
     * MyMemory API.
     *
     * @param titulo título que será traduzido
     * @param linguaOriginal idioma original do título
     * @return título traduzido para português do Brasil
     */
    @Override
    public String traduzirTitulo(String titulo, String linguaOriginal) {
        return myMemoryAPIService.traduzir(titulo, linguaOriginal + "|" + LINGUA_TRADUCAO)
                .getResponseData().getTranslatedText();
    }

    /**
     * Traduz a descrição de um livro para português do Brasil.
     *
     * <p>Caso a descrição ultrapasse o limite de 500 caracteres aceito pela
     * API, ela é dividida em trechos menores, procurando utilizar pontos de
     * separação próximos ao limite para preservar a estrutura do texto.</p>
     *
     * @param descricao descrição que será traduzida
     * @param linguaOriginal idioma original da descrição
     * @return descrição traduzida para português do Brasil
     */
    @Override
    public String traduzirDescricao(String descricao, String linguaOriginal) {
        String langPair = linguaOriginal + "|" + LINGUA_TRADUCAO;

        // Descrições curtas podem ser traduzidas diretamente pela API.
        if (descricao.length() <= 500) {
            return traduzirParte(descricao, langPair);
        }

        StringBuilder descricaoTraduzida = new StringBuilder();
        int posicaoAtual = 0;

        // Divide descrições longas em trechos de até 500 caracteres.
        while (posicaoAtual < descricao.length()) {

            int limite = Math.min(posicaoAtual + 500, descricao.length());

            String parte = descricao.substring(posicaoAtual, limite);

            // Procura um ponto de divisão próximo ao limite para preservar as frases.
            int indiceSeparador = encontrarSeparador(parte);

            int fimParte;

            if (indiceSeparador == -1) {
                fimParte = limite;
            } else {
                fimParte = posicaoAtual + indiceSeparador + 1;
            }

            String trecho = descricao.substring(posicaoAtual, fimParte);

            descricaoTraduzida.append(
                    traduzirParte(trecho, langPair)
            );

            posicaoAtual = fimParte;
        }

        return descricaoTraduzida.toString();
    }

    /**
     * Envia um trecho de texto para a MyMemory API e retorna o resultado
     * da tradução.
     *
     * @param parte trecho de texto que será traduzido
     * @param langPair par de idiomas no formato idiomaOrigem|idiomaDestino
     * @return trecho traduzido
     */
    private String traduzirParte(String parte, String langPair) {
        return myMemoryAPIService
                .traduzir(parte, langPair)
                .getResponseData()
                .getTranslatedText();
    }

    /**
     * Procura um ponto adequado para dividir um trecho de texto, priorizando
     * sinais de pontuação próximos ao limite de caracteres e, caso não encontre,
     * utilizando o último espaço disponível.
     *
     * @param parte trecho de texto no qual será procurado um separador
     * @return índice do melhor separador encontrado ou {@code -1} caso nenhum
     *         separador adequado seja encontrado
     */
    private int encontrarSeparador(String parte) {
        int limiteInferior = Math.max(0, parte.length() - 100);
        int melhorIndice = -1;

        for (char separador : List.of('.', '!', '?', ';', ':', ',')) {
            int indice = parte.lastIndexOf(separador);

            if (indice >= limiteInferior && indice > melhorIndice) {
                melhorIndice = indice;
            }
        }

        if (melhorIndice == -1) {
            int indiceEspaco = parte.lastIndexOf(' ');

            if (indiceEspaco >= limiteInferior) {
                melhorIndice = indiceEspaco;
            }
        }

        return melhorIndice;
    }
}
