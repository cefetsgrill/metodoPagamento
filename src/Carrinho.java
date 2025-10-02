import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    // Lista que irá ser o carrinho, tendo o tipo da classe produto para que possa ter nome, id e preço. Nessa ordem.
    List<Produto> carrinho = new ArrayList<>();

    // Metodo para adicionar produto na array list
    public void adicionarProduto(Produto produto){
        carrinho.add(produto);
    }
    public void limparCarrinho(){
        carrinho.clear();
    }

    // Metodo que calcula o preco total do carrinho de maneira modularizada.
    public double calcularPrecototal(){
        double precoTotal = 0.00;
        for(Produto item : carrinho){
            precoTotal += item.getPrecoProduto() * item.getQuantidadeProduto();
        }
        return precoTotal;
    }

    public void mostrarCarrinho(){
        IO.println("--------------- CARRINHO ------------------ ");
        for(Produto item : carrinho){
            double subTotal = item.getPrecoProduto() * item.getQuantidadeProduto();
            // Printando o carrinho utilizando o loop for-each, a cada instância mostrando um produto diferente.
            IO.println("Id: " + item.getIdProduto());
            IO.println("Nome: " + item.getNomeProduto());
            System.out.printf("Valor Unitário: %.2f\n", item.getPrecoProduto());
            IO.println("Quantidade: " + item.getQuantidadeProduto());
            System.out.printf("Subtotal: %.2f\n", subTotal);
            IO.println("-------------------------------------------------");
        }
        System.out.printf("Valor total do carrinho: %.2f\n", calcularPrecototal());
        IO.println("-------------------------------------------------");
    }

}
