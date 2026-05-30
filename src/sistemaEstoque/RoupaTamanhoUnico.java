package sistemaEstoque;

public class RoupaTamanhoUnico extends Peca implements Item {

    public RoupaTamanhoUnico(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
        super(descricao, quantidade, estoqueMinimo, estoqueMaximo);
    }

    @Override
    public void venda() {
        if (quantidade > 0) {
            quantidade -= 1;
        } else {
            System.out.println("Estoque insuficiente para " + descricao);
        }
    }

    @Override
    public void exibirEstoque() {
        System.out.println("Estoque atual de " + descricao + ": " + quantidade);
    }
}