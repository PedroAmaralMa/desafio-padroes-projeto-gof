package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model.dto;

/**
 * DTO utilizado para representar a resposta retornada pela
 * <b>MyMemory API</b>.
 *
 * <p>Contém os dados referentes ao resultado da tradução realizada
 * pela API.</p>
 */
public class MyMemoryAPIResponse {

    private ResponseData responseData;

    /**
     * Representa os dados da resposta de tradução retornados pela API.
     *
     * <p>Contém o texto resultante da tradução.</p>
     */
    public static class ResponseData{
        private String translatedText;

        public String getTranslatedText() {
            return translatedText;
        }

        public void setTranslatedText(String translatedText) {
            this.translatedText = translatedText;
        }
    }

    public ResponseData getResponseData() {
        return responseData;
    }

    public void setResponseData(ResponseData responseData) {
        this.responseData = responseData;
    }
}
