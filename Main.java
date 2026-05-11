/*
    PUC-PR
    Aluno: Cauê Rodrigo Schioma dos Santos
    Curso: Análise e Desenvolvimento de Sistemas

            O grafo está implementado na classe Biblioteca. Para acessar o sistema de recomendações durante a execução
        do código, é necessário escolher a opção "Cliente", ver a lista de Livros e escolher um para visualizar. Ao
        visualizar um livro, abaixo terá as recomendações e a confirmação de empréstimo ou não.
            O Djikstra está implementado também na classe biblioteca. Para ver o resultado, é da mesma forma que no
        trabalho anterior. A diferença agora é que o algoritmo de Djikstra está implementado e adaptado para retornar
        uma visualização mais agradável ao usuário.
 */

import java.util.*;
import java.util.HashMap;

class Livro {
    private String titulo;
    private String autor;
    private int ano;
    public boolean emprestado;

    public Livro (String titulo, String autor, int ano, boolean emprestado){
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.emprestado = emprestado;
    }

    @Override
    public String toString (){
        return "Título: " + titulo + " | Autor: " + autor;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public String getInformacoes() {return this.titulo + " | " + this.autor + " | " + this.ano;}

    public void setEmprestar(boolean emprestar) {
        this.emprestado = emprestar;
    }
}

class Biblioteca {
    //Inicializando instâncias
    LinkedList<Livro> listaLivros = new LinkedList<>();
    Stack<String> historicoNavegacao = new Stack<>();
    Queue<String> filaEspera = new LinkedList<>();
    Scanner sc = new Scanner(System.in);
    HashMap<Livro, Set<Livro>> recomendacoes = new HashMap<>();

    public void criarLivrosPadroesERecomendacoes() {
        //Criando livros padrões
        Livro livroPadrao1 = new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881, false);
        listaLivros.add(livroPadrao1);
        Livro livroPadrao2 = new Livro("Dom Casmurro", "Machado de Assis", 1889, false);
        listaLivros.add(livroPadrao2);
        Livro livroPadrao3 = new Livro("O Alienista", "Machado de Assis", 1882, false);
        listaLivros.add(livroPadrao3);
        Livro livroPadrao4 = new Livro("Quincas Borba", "Machado de Assis", 1891, false);
        listaLivros.add(livroPadrao4);
        Livro livroPadrao5 = new Livro("Ragnarök - Vol. 1", "Lee Myung-Jin", 1998, false);
        listaLivros.add(livroPadrao5);
        Livro livroPadrao6 = new Livro("Ragnarök - Vol. 2", "Lee Myung-Jin", 1998, false);
        listaLivros.add(livroPadrao6);
        Livro livroPadrao7 = new Livro("Ragnarök - Vol. 3", "Lee Myung-Jin", 1999, false);
        listaLivros.add(livroPadrao7);
        Livro livroPadrao8 = new Livro("A Hora da Estrela", "Clarice Lispector", 1977, false);
        listaLivros.add(livroPadrao8);
        Livro livroPadrao9 = new Livro("Água Viva", "Clarice Lispector", 1973, false);
        listaLivros.add(livroPadrao9);
        Livro livroPadrao10 = new Livro("Felicidade Clandestina", "Clarice Lispector", 1971, false);
        listaLivros.add(livroPadrao10);

        //Criando recomendações
        recomendacoes.put(listaLivros.get(0), new HashSet<>());
        recomendacoes.put(listaLivros.get(1), new HashSet<>());
        recomendacoes.put(listaLivros.get(2), new HashSet<>());
        recomendacoes.put(listaLivros.get(3), new HashSet<>());
        recomendacoes.put(listaLivros.get(4), new HashSet<>());
        recomendacoes.put(listaLivros.get(5), new HashSet<>());
        recomendacoes.put(listaLivros.get(6), new HashSet<>());
        recomendacoes.put(listaLivros.get(7), new HashSet<>());
        recomendacoes.put(listaLivros.get(8), new HashSet<>());
        recomendacoes.put(listaLivros.get(9), new HashSet<>());

        // Colocando as recomendações
        /*
            Criei 3 grupos de livros: Um com os livros do Machado de Assis; Outro com os manhwa  de Lee Myung-Jin; E por
            último os livros de Clarice Lispector.
            O código abaixo faz com que os livros recomendem os outros livros do seu respectivo grupo.
         */
        recomendacoes.get(listaLivros.get(0)).add(listaLivros.get(1));
        recomendacoes.get(listaLivros.get(0)).add(listaLivros.get(2));
        recomendacoes.get(listaLivros.get(1)).add(listaLivros.get(0));
        recomendacoes.get(listaLivros.get(1)).add(listaLivros.get(2));
        recomendacoes.get(listaLivros.get(2)).add(listaLivros.get(0));
        recomendacoes.get(listaLivros.get(2)).add(listaLivros.get(1));
        recomendacoes.get(listaLivros.get(3)).add(listaLivros.get(1));
        recomendacoes.get(listaLivros.get(3)).add(listaLivros.get(2));
        recomendacoes.get(listaLivros.get(4)).add(listaLivros.get(5));
        recomendacoes.get(listaLivros.get(4)).add(listaLivros.get(6));
        recomendacoes.get(listaLivros.get(5)).add(listaLivros.get(4));
        recomendacoes.get(listaLivros.get(5)).add(listaLivros.get(6));
        recomendacoes.get(listaLivros.get(6)).add(listaLivros.get(4));
        recomendacoes.get(listaLivros.get(6)).add(listaLivros.get(5));
        recomendacoes.get(listaLivros.get(7)).add(listaLivros.get(8));
        recomendacoes.get(listaLivros.get(7)).add(listaLivros.get(9));
        recomendacoes.get(listaLivros.get(8)).add(listaLivros.get(7));
        recomendacoes.get(listaLivros.get(8)).add(listaLivros.get(9));
        recomendacoes.get(listaLivros.get(9)).add(listaLivros.get(7));
        recomendacoes.get(listaLivros.get(9)).add(listaLivros.get(8));
    }

    //Funções dos Livros
    public void adicionarLivro() {
        sc.nextLine();
        System.out.println("Por favor, digite o título do livro: ");
        String livroTitulo = sc.nextLine();
        System.out.println("Por favor, digite o autor do livro: ");
        String livroAutor = sc.nextLine();
        System.out.println("Por favor, digite o ano do livro: ");
        int livroAno = sc.nextInt();
        Livro novoLivro = new Livro(livroTitulo, livroAutor, livroAno, false);
        listaLivros.add(novoLivro);
    }

    public void listarLivros(int opcaoUsuario) {
        Scanner sc = new Scanner(System.in);
        if (listaLivros.isEmpty()) {
            System.out.println("A lista está vazia!");
        } else {
            for (Livro livro : listaLivros) {
                System.out.println(listaLivros.indexOf(livro) + "." + livro.getTitulo());
            }
        }
        System.out.println("Deseja visualizar um livro? \n 1. Sim \n 2. Não \n");
        int opcaoLista = sc.nextInt();
        if (opcaoLista == 1) {
            System.out.print("Digite o index: ");
            int indexLivro = sc.nextInt();
            System.out.println(listaLivros.get(indexLivro).getInformacoes());
            adicionarElementoHistorico(indexLivro);
            System.out.println("Pessoas que leram este livro também gostaram de: " + Djikstra(recomendacoes, listaLivros.get(indexLivro)).toString());
            System.out.println("Gostaria de emprestá-lo? \n 1. Sim \n 2. Não ");
            int opcaoEmprestar = sc.nextInt();
            if (opcaoEmprestar == 1) {
                emprestarLivro(indexLivro);
            } else if (opcaoEmprestar == 2) {
                System.out.println("Retornando...");
            } else {
                System.out.println("Por favor, digite uma opção válida! \n Retornando...");
            }

        } else if (opcaoLista == 2) {
            System.out.print("Retornando...");
        }
    }

    public void removerLivro() {
        if (listaLivros.isEmpty()) {
            System.out.println("Não é possível remover.");
        } else {
            System.out.println("Digite o index do livro a ser removido: ");
            int livroARemover = sc.nextInt();
            listaLivros.remove(livroARemover);
        }
    }

    public void emprestarLivro(int opcaoEmprestar) {
        if (listaLivros.get(opcaoEmprestar).emprestado == true) {
            System.out.println("O livro que você deseja já está emprestado. Deseja entrar na fila de espera? \n 1. Sim" +
                    " \n 2. Não");
            int opcaoFiladeEspera = sc.nextInt();
            if (opcaoFiladeEspera == 1) {
                sc.nextLine();
                System.out.println("Por favor, digite seu nome!");
                String nome = sc.nextLine();
                adicionarFilaEspera(nome);
            } else if (opcaoFiladeEspera == 2) {
                System.out.println("Tudo bem! \n Retornando...");
            } else {
                System.out.println("Por favor, digite um valor válido!");
            }
        } else if (listaLivros.get(opcaoEmprestar).emprestado == false) {
            listaLivros.get(opcaoEmprestar).emprestado = true;
            System.out.println("Prontinho! Agora, o livro é temporariamente seu! \n Retornando...");
        }
    }

    public void devolverLivro() {
        for (Livro livro : listaLivros) {
            System.out.println(listaLivros.indexOf(livro) + "." + livro.getTitulo());
        }
        System.out.println("Qual o index do livro que deseja devolver?");
        int indexLivro = sc.nextInt();
        if (listaLivros.get(indexLivro).emprestado = false) {
            System.out.println("Este livro não está emprestado!");
        } else if (listaLivros.get(indexLivro).emprestado = true && filaEspera.isEmpty()) {
            System.out.println("Livro devolvido!");
            listaLivros.get(indexLivro).emprestado = false;
        } else {
            System.out.println("Pronto! Agora o livro que você devolveu pertence à " + removerFilaEspera());
        }
    }

    //Funções do histórico

    public void adicionarElementoHistorico(int index) {
        String livroHistorico = listaLivros.get(index).toString();
        historicoNavegacao.add(livroHistorico);
    }

    public void limparHistorico(int opcaoLimparHistorico) {
        if (opcaoLimparHistorico == 1) {
            for (String livro : historicoNavegacao) {
                System.out.println("Removendo: " + historicoNavegacao.removeLast());
            }
        } else if (opcaoLimparHistorico == 2) {
            System.out.println("Tudo bem! \n Retornando ao menu...");
        } else {
            System.out.println("Por favor, digite uma opção válida! \n Retornando ao menu...");
        }
    }

    public void visualizarHistorico() {
        for (String livro : historicoNavegacao) {
            System.out.println(livro);
        }
    }

    // Funções da fila de espera

    public void adicionarFilaEspera(String nomePessoa) {
        filaEspera.add(nomePessoa);
    }

    public String removerFilaEspera() {
        if (!filaEspera.isEmpty()) {
            return filaEspera.remove();
        } else {
            return "";
        }
    }

    public LinkedList<Livro> Djikstra(HashMap<Livro, Set<Livro>> grafo, Livro origem) {
        Map<Livro, Integer> distancias = new HashMap<>();
        LinkedList <Livro> apenasRecomendacoes = new LinkedList<>();
        Queue<Livro> fila = new LinkedList<>();

        distancias.put(origem, 0);
        fila.add(origem);

        while (!fila.isEmpty()) {
            Livro atual = fila.poll();
            int distanciaAtual = distancias.get(atual);
            for (Livro vizinho : grafo.getOrDefault(atual, new HashSet<>())) {
                if (!distancias.containsKey(vizinho)) {
                    distancias.put(vizinho, distanciaAtual + 1);
                    fila.add(vizinho);
                    apenasRecomendacoes.add(vizinho);
                }
            }
        }
        return apenasRecomendacoes;
    }

}


    public class Main {
        public static void main(String[] args) {
            // Inicializando instâncias e variáveis
            Scanner scanner = new Scanner(System.in);
            Biblioteca bibliotecaVirutal = new Biblioteca();
            bibliotecaVirutal.criarLivrosPadroesERecomendacoes();

            while (true) {
                System.out.println("Qual o tipo de usuário? \n 1. Administrador \n 2. Cliente \n 0. Sair");
                int opcaoUsuario = scanner.nextInt();
                if (opcaoUsuario == 1) {
                    System.out.println("O que deseja fazer? \n 1. Adicionar Livro \n 2. Remover Livro \n 3. Ver lista" +
                            " \n 0. Sair");
                    int opcaoAdminstrador = scanner.nextInt();
                    switch (opcaoAdminstrador) {
                        case 1: // Adicionar Livro
                            bibliotecaVirutal.adicionarLivro();
                            continue;
                        case 2: // Remover Livro
                            bibliotecaVirutal.listarLivros(opcaoUsuario); //
                            bibliotecaVirutal.removerLivro();
                            continue;
                        case 3:
                            bibliotecaVirutal.listarLivros(opcaoUsuario);
                            continue;
                        case 0:
                            continue;
                        default:
                            System.out.println("Insira um valor válido!");
                            continue;
                    }
                } else if (opcaoUsuario == 2) {
                    System.out.println("O que deseja fazer? \n 1. Ver lista de livros \n 2. Devolver Livro \n 3. Ver" +
                            " Histórico \n 0. Sair");
                    int opcaoCliente = scanner.nextInt();
                    switch (opcaoCliente) {
                        case 1:
                            bibliotecaVirutal.listarLivros(opcaoUsuario);
                            continue;
                        case 2:
                            bibliotecaVirutal.devolverLivro();
                            continue;
                        case 3:
                            System.out.print("Histórico: ");
                            bibliotecaVirutal.visualizarHistorico();
                            System.out.println("Deseja limpar o histórico? \n 1. Sim \n 2. Não");
                            int opcaoLimparHistorico = scanner.nextInt();
                            bibliotecaVirutal.limparHistorico(opcaoLimparHistorico);
                            continue;
                        case 0:
                            continue;
                    }
                } else if (opcaoUsuario == 0) {
                    break;
                } else {
                    System.out.print("Você digitou uma opção inválida!");
                }
                break;
            }
        }
}
