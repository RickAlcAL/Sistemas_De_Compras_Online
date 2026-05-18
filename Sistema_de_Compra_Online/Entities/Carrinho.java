package Sistema_de_Compra_Online.Entities;

import java.util.ArrayList;

public class Carrinho {

    public ArrayList<Integer> itensEscolhidos = new ArrayList<>();
    public double precoCarrinho = 0;
    public double valorFinal = 0;

    public void adicionarAoCarrinho (Produto prod) {
        itensEscolhidos.add(prod.produtoAtual);
        precoCarrinho += prod.precosProdutos[prod.produtoAtual];
    }

    public boolean verificadorFrete () {
        if (precoCarrinho > 500) {
            return true;
        }else {
            return false;
        }
    }

    public double precoTotal () {
        if (verificadorFrete()) {
            valorFinal = precoCarrinho + 25;
        }else {
            valorFinal = precoCarrinho;
        }
        return valorFinal;
    }

    public String exibirCarrinhoUsuario (Produto prod) {

        String carrinho = " ";

        for (int i = 0; i < itensEscolhidos.size(); i ++){
            String stringCarrito = " ";
            stringCarrito += "Nome: " + prod.nomeProdutos[itensEscolhidos.get(i)] + " | Preço: " + String.format("R$ %.2fn", prod.precosProdutos[itensEscolhidos.get(i)]);
            carrinho += stringCarrito;
        }
        return carrinho;
    }
}
