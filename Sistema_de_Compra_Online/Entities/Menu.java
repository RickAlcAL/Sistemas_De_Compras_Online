package Sistema_de_Compra_Online.Entities;

import java.util.Random;
import java.util.Scanner;

public class Menu {
    private Scanner sc = new Scanner(System.in); // Alterado para sc
    private Random random = new Random();
    private Produto produto = new Produto();
    private Carrinho carrinho = new Carrinho();
    private Pagamento pagamento = new Pagamento();
    private Cliente cliente = new Cliente();

    public void iniciar() {
        int opcao = -1;

        System.out.println("=================================================");
        System.out.println("              LOJA VIRTUAL - TECH SHOP           ");
        System.out.println("=================================================");

        while (opcao != 0) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Ver Produtos e Adicionar ao Carrinho");
            System.out.println("2 - Ver Meu Carrinho");
            System.out.println("3 - Finalizar Compra (Checkout)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite apenas números.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n--- PRODUTOS DISPONÍVEIS ---");
                    for (int i = 0; i < produto.nomeProdutos.length; i++) {
                        System.out.printf("%d - %s | R$ %.2f\n", i, produto.nomeProdutos[i], produto.precosProdutos[i]);
                    }
                    System.out.print("Digite o número do produto: ");
                    int escolha = Integer.parseInt(sc.nextLine());

                    if (escolha >= 0 && escolha < produto.nomeProdutos.length) {
                        produto.produtoAtual = escolha;
                        carrinho.adicionarAoCarrinho(produto);
                        System.out.println('"' + produto.nomeProdutos[escolha] + '"' + " adicionado!");
                    } else {
                        System.out.println("Digite uma opção correta");
                    }
                    break;

                case 2:
                    System.out.println("\n--- SEU CARRINHO ---");
                    if (carrinho.itensEscolhidos.isEmpty()) {
                        System.out.println("Carrinho vazio.");
                    } else {
                        System.out.println(carrinho.exibirCarrinhoUsuario(produto));
                        System.out.printf("Subtotal: R$ %.2f\n", carrinho.precoCarrinho);
                    }
                    break;

                case 3:
                    System.out.println("\n--- FINALIZAR COMPRA ---");
                    if (carrinho.itensEscolhidos.isEmpty()) {
                        System.out.println("Seu carrinho está vazio.");
                        break;
                    }
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();
                    System.out.print("Forma de Pagamento: ");
                    String formaPagto = sc.nextLine();

                    System.out.printf("Valor Total: R$ %.2f\n", carrinho.precoTotal());

                    System.out.print("Digite o número do cartão (16 dígitos): ");
                    String numCartao = sc.nextLine();

                    if (pagamento.verificacaoCartao(numCartao)) {
                        int numeroPedido = pagamento.geradorPedido(random);
                        System.out.println("Número do pedido: #" + numeroPedido);
                        System.out.println("“Compra realizada com sucesso.”");
                    } else {
                        System.out.println("“Pagamento não autorizado.”");
                    }
                    return;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
