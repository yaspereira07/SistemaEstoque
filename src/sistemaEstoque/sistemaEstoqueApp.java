package sistemaEstoque;
import java.util.Scanner;
public class sistemaEstoqueApp {

    public static void main(String[] args) {
        Item[] vetorItens = new Item[5];
        
        vetorItens[0] = new RoupaTamanhoUnico("Camisa", 10, 3, 20);
        vetorItens[1] = new RoupaTamanhoUnico("Saia", 5, 2, 15);
        vetorItens[2] = new Acessorio("Cinto", 8, 2, 10);
        vetorItens[3] = new Acessorio("Pulseira", 15, 5, 30);
        vetorItens[4] = new RoupaPMG("Saída de praia", 4, 3, 5, 3, 10);

        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 5) {
            System.out.println("\n MENU");
            for (int i = 0; i < vetorItens.length; i++) {
                System.out.println(i + " - " + vetorItens[i].getDescricao());
            }
            System.out.println("5 - Sair do sistema");
            System.out.print("Escolha uma opcao: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

                if (opcao >= 0 && opcao <= 4) {
                    vetorItens[opcao].venda();
                    vetorItens[opcao].reposicaoEstoque();
                    vetorItens[opcao].exibirEstoque();
                } else if (opcao != 5) {
                    System.out.println("Opcao invalida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Entrada invalida. Digite um numero.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            }
        }

        System.out.println("\n ESTOQUE FINAL");
        for (Item item : vetorItens) {
            item.exibirEstoque();
        }
        
        sc.close();
    }
}