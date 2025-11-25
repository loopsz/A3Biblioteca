package biblioteca;

public class Livro {

    private String titulo;
    private String autor;
    private int ano;
    private int paginas;
    private String editora;
    private String genero;

    public Livro(String titulo, String autor, int ano, int paginas, String editora, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.paginas = paginas;
        this.editora = editora;
        this.genero = genero;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAno() { return ano; }
    public int getPaginas() { return paginas; }   
    public String getEditora() { return editora; } 
    public String getGenero() { return genero; }

    public String salvarFormato() {
        return titulo + ";" + autor + ";" + ano + ";" + paginas + ";" + editora + ";" + genero;
    }

    public static Livro carregarFormato(String linha) {
        String[] p = linha.split(";");
        return new Livro(
                p[0],
                p[1],
                Integer.parseInt(p[2]),
                Integer.parseInt(p[3]),
                p[4],
                p[5]
        );
    }

    
    public String toString() {
        return "Título: " + titulo +
               " | Autor: " + autor +
               " | Ano: " + ano +
               " | Páginas: " + paginas +
               " | Editora: " + editora +
               " | Gênero: " + genero;
    }
}
