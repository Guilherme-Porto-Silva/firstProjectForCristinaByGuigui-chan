import java.util.ArrayList;

import java.util.Scanner;

public class Principal {

    public static Scanner scanf = new Scanner(System.in);

    private static ArrayList<Livro> livros = new ArrayList<>();

    private static ArrayList<PecaCarro> pecas = new ArrayList<>();

    private static ArrayList<Alimenticio> alimentos = new ArrayList<>();

    public static void menu () {

        for (int i = 0; i < 20; i++) System.out.print('=');

        System.out.println("""
                1 - Criar um produto
                2 - Mudar o estoque de um produto em sua ArrayList
                3 - Calcular valor total do estoque de um produto
                4 - Imprimir todos os produtos de um tipo
                5 - Imprimir todos os produtos cadastrados
                6 - Fechar o programa
                
                Digite, abaixo, o índice da sua escolha.
                """);

        for (int i = 0; i < 20; i++) System.out.print('=');
    }

    public static void chamaMudaEstoque (String produto) {

        System.out.print("\nDigite o índice do " + produto + " do qual queres atualizar o estoque, dentro da lista de " + produto + "s: ");

        int indice = Integer.parseInt(scanf.nextLine());

        System.out.print("\nDigite a quantidade de livros que queres adicionar: ");

        int quantidade = Integer.parseInt(scanf.nextLine());

        livros.get(indice).mudaEstoque(quantidade);
    }

    public static void calculaEstoque (byte opicao) {

        int quantidade = 0;

if(opicao == 1) for (int i = 0; i < livros.size(); i++) quantidade += livros.get(i).getQuantidade();

else if(opicao == 2) for (int i = 0; i < pecas.size(); i++) quantidade += pecas.get(i).getQuantidade();

        else for (int i = 0; i < alimentos.size(); i++) quantidade += alimentos.get(i).getQuantidade();

System.out.println("\nO estoque tem " + quantidade + ", no total.");
    }

    public static void main() {

        byte opicao = 0;

        do {

            menu();

            opicao = (byte) Integer.parseInt(scanf.nextLine());

            switch (opicao) {

                case 1:

                    do {

                    System.out.print("""
                            Podes criar:
                            
                            1 - Um livro
                            2 - Uma peça de um carro
                            3 - Um alimento
                            
                            Digite o índice correspondente: """);

                    opicao = (byte) Integer.parseInt(scanf.nextLine());

                    } while (opicao != 1 && opicao != 2 && opicao != 3);

                    switch (opicao) {

                        case 1:

                            System.out.println("""
                                    Precisaremos de algumas informações para criar seu livro.
                                    Você precisa digitá-las na ordem que as informarei.
                                    
                                    - Um código de identificação, que deve ser um número inteiro
                                    - Uma descrição do livro, que deve ser um pequeno texto
                                    - O nome de quem criou o livro
                                    - Quantas páginas o livro tem (digite apenas o número)
                                    """);

      Livro livro = new Livro(Integer.parseInt(scanf.nextLine()), scanf.nextLine(), scanf.nextLine(), Integer.parseInt(scanf.nextLine()));

                        livros.add(livros.toArray().length, livro);

                            break;

                        case 2:

                            System.out.println("""
                                    Precisaremos de algumas informações para criar essa peça que você queria.
                                    Você precisa digitá-las na ordem que as informarei.
                                    
                                    - Um código de identificação, que deve ser um número inteiro
                                    - Uma descrição da peça, que deve ser um pequeno texto
                                    - O tipo do carro do qual ela é uma peça
                                    - A marca do carro
                                    """);

                            PecaCarro peca = new PecaCarro(Integer.parseInt(scanf.nextLine()), scanf.nextLine(), scanf.nextLine(), scanf.nextLine());

                            pecas.add(pecas.toArray().length, peca);

                            break;

                        case 3:

                            System.out.println("""
                                    Precisaremos de algumas informações para por comida na mesa.
                                    Você precisa digitá-las na ordem que as informarei.
                                    
                                    - Um código de identificação, que deve ser um número inteiro
                                    - Uma descrição da comida, que deve ser um pequeno texto
                                    - A validade da comida
                                    """);

                        Alimenticio comida = new Alimenticio(Integer.parseInt(scanf.nextLine()), scanf.nextLine(), scanf.nextLine());

                            alimentos.add(alimentos.toArray().length, comida);

                            break;
                    }

                    break;

                case 2:

                    System.out.print("""
                            Pode ser mudado o estoque de:
                            
                            1 - livros
                            2 - peças de carro
                            3 - alimentos
                            
                            Digite o índice correspondente: """);

                    do{
                        opicao = (byte) Integer.parseInt(scanf.nextLine());

                        switch (opicao) {

                            case 1 -> chamaMudaEstoque("livro");

                            case 2 -> chamaMudaEstoque("peças de carro");

                            case 3 -> chamaMudaEstoque("alimento");

                            default -> System.out.print("\nOpção inválida. Digite outra: ");
                        }

                    } while (opicao != 1 && opicao != 2 && opicao != 3);

                    break;

                case 3:

                    System.out.print("""
                            Calcularemos o estoque total de:
                            
                            1 - livros
                            2 - peças de carro
                            3 - alimentos
                            
                            Digite o índice correspondente: """);

                    do{
                        opicao = (byte) Integer.parseInt(scanf.nextLine());

            if(opicao != 1 && opicao != 2 && opicao != 3) System.out.print("\nOpção inválida. Digite outra: ");

                         else calculaEstoque(opicao);

                    } while (opicao != 1 && opicao != 2 && opicao != 3);

                    break;

                case 4:
                    
                    System.out.print("""
            De qual tipo de produto desejas imprimir todos os nomes e quantidades?
            
            1 - livros
            2 - peças de carro
            3 - alimentos
            
            Digite o índice correspondente: """);

                    do {
                        opicao = (byte) Integer.parseInt(scanf.nextLine());

                        switch (opicao) {

                            case 1 -> {

                                if (livros.isEmpty()) System.out.println("\nNenhum livro cadastrado.");

                                else {

                                    System.out.println("\nLivros em estoque:");

                                    for (Livro l : livros)

                                        System.out.println("Temos " + l.getQuantidade() + " " + l.getDescricao() + "(s) estocados.");
                                }
                            }

                            case 2 -> {

                                if (pecas.isEmpty()) System.out.println("\nNenhuma peça de carro cadastrada.");

                                else {

                                    System.out.println("\nPeças de carro em estoque:");
                                    for (PecaCarro p : pecas)

                                        System.out.println("Temos " + p.getQuantidade() + " " + p.getDescricao() + "(s) estocadas.");
                                }
                            }

                            case 3 -> {

                                if (alimentos.isEmpty()) System.out.println("\nNenhum alimento cadastrado.");

                                else {

                                    System.out.println("\nAlimentos em estoque:");
                                    for (Alimenticio a : alimentos)

                                        System.out.println("Temos " + a.getQuantidade() + " " + a.getDescricao() + "(s) estocadas.");
                                }
                            }

                            default -> System.out.print("\nOpção inválida. Digite outra: ");
                        }

                    } while (opicao != 1 && opicao != 2 && opicao != 3);

                    break;

                case 5:

                    System.out.println("\n=== Estoque completo de todos os produtos ===");

                    if (livros.isEmpty() && pecas.isEmpty() && alimentos.isEmpty())

                        System.out.println("\nNenhum produto cadastrado até o momento.");

                    if (!livros.isEmpty()) {

                        System.out.println("\nLivros:");
                        for (Livro l : livros)

                            System.out.println("Temos " + l.getQuantidade() + " " + l.getDescricao() + "(s) estocados.");
                    }

                    if (!pecas.isEmpty()) {

                        System.out.println("\nPeças de carro:");
                        for (PecaCarro p : pecas)

                            System.out.println("Temos " + p.getQuantidade() + " " + p.getDescricao() + "(s) estocadas.");
                    }

                    if (!alimentos.isEmpty()) {

                        System.out.println("\nAlimentos:");

                        for (Alimenticio a : alimentos)

                            System.out.println("Temos " + a.getQuantidade() + " " + a.getDescricao() + "(s) estocadas.");
                    }

                    break;

                case 6:

                    System.out.println("""
                            Muito obrigado por escolher os serviços Guigui-chan!
                            
                            Espero ter ajudado.
                            """);

                    break;

                default:

                    System.out.print("\nOpção inválida. Digite outra: ");

                    break;

            }

        } while (opicao != 6);
    }
}