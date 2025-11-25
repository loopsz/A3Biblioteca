package biblioteca;

import java.io.*;
import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> livros = new ArrayList<>();
    private final String ARQUIVO = "biblioteca.txt";

    public Biblioteca() {
        carregar();
    }

    // Cadastrar livro
    public void cadastrar(Livro l) {
        livros.add(l);
        salvar();
        System.out.println("Livro cadastrado!");
    }

    // Listar todos os livros 
    public void listar() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        System.out.println("\n================================================================================================================");
        System.out.println("                                              LISTA DE LIVROS                                                  ");
        System.out.println("================================================================================================================");
        System.out.printf("%-3s %-35s %-25s %-6s %-8s %-20s %-20s\n",
                "No", "Título", "Autor", "Ano", "Páginas", "Editora", "Gênero");
        System.out.println("----------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < livros.size(); i++) {
            Livro l = livros.get(i);

            System.out.printf("%-3d %-35s %-25s %-6d %-8d %-20s %-20s\n",
                    (i + 1),
                    l.getTitulo(),
                    l.getAutor(),
                    l.getAno(),
                    l.getPaginas(),
                    l.getEditora(),
                    l.getGenero()
            );
        }

        System.out.println("----------------------------------------------------------------------------------------------------------------\n");
    }

    // Excluir por título
    public void excluirPorTitulo(String titulo) {
        boolean achou = false;

        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getTitulo().equalsIgnoreCase(titulo)) {
                livros.remove(i);
                achou = true;
                break;
            }
        }

        if (achou) {
            salvar();
            System.out.println("Livro removido!");
        } else {
            System.out.println("Nenhum livro encontrado com esse título.");
        }
    }

 // Pesquisa por título (funciona com parte do título)
    public void pesquisarPorTituloParcial(String titulo) {
        titulo = titulo.toLowerCase();
        boolean achou = false;

        System.out.println("\n===============================================");
        System.out.println("            RESULTADOS DA PESQUISA             ");
        System.out.println("===============================================");

        for (Livro l : livros) {
            if (l.getTitulo().toLowerCase().contains(titulo)) {
                achou = true;

                System.out.println(
                    "Título: " + l.getTitulo() +
                    " | Autor: " + l.getAutor() +
                    " | Ano: " + l.getAno() +
                    " | Páginas: " + l.getPaginas() +
                    " | Editora: " + l.getEditora() +
                    " | Gênero: " + l.getGenero()
                );
            }
        }

        if (!achou) {
            System.out.println("Nenhum livro encontrado contendo esse título.");
        }

        System.out.println("===============================================\n");
    }

    
    // Listar por critério (titulo, autor, ano, genero)
    public void listarPorCriterio(String criterio) {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        // Bubble sort simples
        for (int i = 0; i < livros.size() - 1; i++) {
            for (int j = 0; j < livros.size() - 1 - i; j++) {
                if (comparar(livros.get(j), livros.get(j + 1), criterio) > 0) {
                    Livro temp = livros.get(j);
                    livros.set(j, livros.get(j + 1));
                    livros.set(j + 1, temp);
                }
            }
        }

        listar();
    }

    // Comparar livros por critério
    private int comparar(Livro a, Livro b, String criterio) {
        if (criterio == null) return 0;

        criterio = criterio.toLowerCase();

        switch (criterio) {
            case "titulo": return a.getTitulo().compareToIgnoreCase(b.getTitulo());
            case "autor":  return a.getAutor().compareToIgnoreCase(b.getAutor());
            case "ano":    return a.getAno() - b.getAno();
            case "genero": return a.getGenero().compareToIgnoreCase(b.getGenero());
            default:       return 0;
        }
    }

    // Salvar em arquivo
    private void salvar() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Livro l : livros) {
                bw.write(l.salvarFormato());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    // Carregar arquivo
    private void carregar() {
        try {
            File f = new File(ARQUIVO);
            if (!f.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(ARQUIVO));
            String linha;

            while ((linha = br.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    try {
                        Livro l = Livro.carregarFormato(linha);
                        livros.add(l);
                    } catch (Exception e) {
                        // linha inválida -> ignora
                    }
                }
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Erro ao carregar: " + e.getMessage());
        }
    }
}
