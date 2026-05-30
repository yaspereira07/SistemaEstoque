package sistemaEstoque;

import java.util.Scanner;

public class RoupaPMG implements Item {
    private String descricao;
    private int quantidadeP;
    private int quantidadeM;
    private int quantidadeG;
    private int estoqueMinimo;
    private int estoqueMaximo;

    public RoupaPMG(String descricao, int p, int m, int g, int min, int max) {
        this.descricao = descricao;
        this.quantidadeP = p;
        this.quantidadeM = m;
        this.quantidadeG = g;
        this.estoqueMinimo = min;
        this.estoqueMaximo = max;
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public void venda() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o tamanho (P, M ou G) vendido para " + descricao + ": ");
        String tamanho = sc.nextLine().trim().toUpperCase();

        switch (tamanho) {
            case "P":
                if (quantidadeP > 0) quantidadeP--;
                else System.out.println("Estoque de P insuficiente.");
                break;
            case "M":
                if (quantidadeM > 0) quantidadeM--;
                else System.out.println("Estoque de M insuficiente.");
                break;
            case "G":
                if (quantidadeG > 0) quantidadeG--;
                else System.out.println("Estoque de G insuficiente.");
                break;
            default:
                System.out.println("Tamanho inválido.");
                break;
        }
    }

    @Override
    public void reposicaoEstoque() {
        if (quantidadeP < estoqueMinimo) quantidadeP = estoqueMaximo;
        if (quantidadeM < estoqueMinimo) quantidadeM = estoqueMaximo;
        if (quantidadeG < estoqueMinimo) quantidadeG = estoqueMaximo;
    }

    @Override
    public void exibirEstoque() {
        System.out.println("Estoque de " + descricao + " -> P: " + quantidadeP + " | M: " + quantidadeM + " | G: " + quantidadeG);
    }
}