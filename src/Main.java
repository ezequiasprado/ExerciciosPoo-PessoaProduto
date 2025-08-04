import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        Pessoa ravila = new Pessoa();
//        System.out.println("Digite o nome:");
//        ravila.setNome(sc.next());
//        System.out.println("Digite a idade:");
//        ravila.setIdade(sc.nextInt());
//
//        System.out.println("Nome:"+ravila.getNome());
//        System.out.println("idade:"+ravila.getIdade());
        Produto produto = new Produto();

        System.out.println("digite o nome do produto?");
        produto.nome = sc.next();
        System.out.println("digite o preço do produto:");
        produto.preco = sc.nextDouble();
        System.out.println("Digite o percentual de desconto em numero inteiro:");
        double percentual = sc.nextDouble();
        System.out.println("Produto com desconto: "+
        produto.getPrecoComDesconto(percentual) );
    }

}