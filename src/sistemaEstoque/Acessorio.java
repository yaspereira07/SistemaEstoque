package sistemaEstoque;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Acessorio extends Peca implements Item {

    public Acessorio(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
        super(descricao, quantidade, estoqueMinimo, estoqueMaximo);
    }

    @Override
    public void venda() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a quantidade vendida de " + descricao + ": ");
        try {
            int qtdVendida = sc.nextInt();
            if (qtdVendida > 0 && qtdVendida <= quantidade) {
                quantidade -= qtdVendida;
            } else {
                System.out.println("Quantidade inválida ou estoque insuficiente.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Você deve digitar um número inteiro.");
        }
    }

    @Override
    public void exibirEstoque() {
        System.out.println("Estoque atual de " + descricao + ": " + quantidade);
    }
}