package biblioteca;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== BEM VINDO A SUA BIBLIOTECA ONLINE ====");
            System.out.println("1 - Cadastrar livros");
            System.out.println("2 - Exibir todos os livros");
            System.out.println("3 - Buscar livros por critério");
            System.out.println("4 - Excluir livro");
            System.out.println("5 - Buscar livro por título");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");

            int op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {
                System.out.print("Título: ");
                String t = sc.nextLine();

                System.out.print("Autor: ");
                String a = sc.nextLine();

                System.out.print("Ano: ");
                int ano = sc.nextInt();

                System.out.print("Páginas: ");
                int p = sc.nextInt();
                sc.nextLine();

                System.out.print("Editora: ");
                String e = sc.nextLine();

                System.out.print("Gênero: ");
                String g = sc.nextLine();

                biblioteca.cadastrar(new Livro(t, a, ano, p, e, g));

            } else if (op == 2) {

                biblioteca.listar();

            } else if (op == 3) {

                System.out.print("Critério (Título / Autor / Ano / Gênero): ");
                String c = sc.nextLine();
                biblioteca.listarPorCriterio(c);

            } else if (op == 4) {

                System.out.print("Título do livro para excluir: ");
                String t = sc.nextLine();
                biblioteca.excluirPorTitulo(t);

            } else if (op == 5) {

                System.out.print("Digite o título do livro: ");
                String t = sc.nextLine();
                biblioteca.pesquisarPorTituloParcial(t);

            } else if (op == 6) {

                break;

            } else {
                System.out.println("Opção inválida.");
            }
        }
    }
}
