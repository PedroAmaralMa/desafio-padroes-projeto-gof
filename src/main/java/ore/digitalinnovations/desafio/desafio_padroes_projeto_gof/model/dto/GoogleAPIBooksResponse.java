package ore.digitalinnovations.desafio.desafio_padroes_projeto_gof.model.dto;

import java.util.List;

/**
 * DTO utilizado para representar a resposta retornada pela
 * <b>Google Books API</b>.
 *
 * <p>A estrutura contém os itens encontrados na consulta e suas
 * respectivas informações bibliográficas.</p>
 */
public class GoogleAPIBooksResponse {
    private List<Items> items;

    /**
     * Representa um item retornado pela Google Books API.
     *
     * <p>Contém o identificador do livro e suas informações bibliográficas.</p>
     */
    public static class Items {
        private String id;

        private VolumeInfo volumeInfo;

        /**
         * Representa as informações bibliográficas de um livro retornadas pela API,
         * como título, autores, editora, data de publicação, descrição, imagem e idioma.
         */
        public static class VolumeInfo {
            private String title;

            private List<String> authors;

            private String publisher;

            private String publishedDate;

            private String description;

            private ImageLinks imageLinks;

            private String language;

            /**
             * Representa os links das imagens associadas ao livro.
             */
            public static class ImageLinks {
                private String thumbnail;

                public String getThumbnail() {
                    return thumbnail;
                }

                public void setThumbnail(String thumbnail) {
                    this.thumbnail = thumbnail;
                }
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public List<String> getAuthors() {
                return authors;
            }

            public void setAuthors(List<String> authors) {
                this.authors = authors;
            }

            public String getPublisher() {
                return publisher;
            }

            public void setPublisher(String publisher) {
                this.publisher = publisher;
            }

            public String getPublishedDate() {
                return publishedDate;
            }

            public void setPublishedDate(String publishedDate) {
                this.publishedDate = publishedDate;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public ImageLinks getImageLinks() {
                return imageLinks;
            }

            public void setImageLinks(ImageLinks imageLinks) {
                this.imageLinks = imageLinks;
            }

            public String getLanguage() {
                return language;
            }

            public void setLanguage(String language) {
                this.language = language;
            }
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public VolumeInfo getVolumeInfo() {
            return volumeInfo;
        }

        public void setVolumeInfo(VolumeInfo volumeInfo) {
            this.volumeInfo = volumeInfo;
        }
    }

    public List<Items> getItems() {
        return items;
    }

    public void setItems(List<Items> items) {
        this.items = items;
    }
}
