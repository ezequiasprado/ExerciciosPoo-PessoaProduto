public class Produto {
    String nome;
    double preco;

    public double getPrecoComDesconto(double percentual){
        double desconto = preco * (percentual/100);
        return preco - desconto;


    }
}
