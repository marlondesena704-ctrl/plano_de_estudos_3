import java.util.Scanner;

public class exer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome do produto comprado: ");
        String produto = sc.nextLine();

        System.out.println("Informe o valor pago pelo(a) " + produto + ": ");
        double valor = sc.nextDouble();

        System.out.println(new String(new char [50]).replace("\0", "\n"));


        if(valor>=2999){
            System.out.println("Nome do produto comprado: " + produto);
            System.out.println("Valor: R$" + valor);
            System.out.println("Categoria: Premium.");
        }else if(valor>=1099){
            System.out.println("Nome do produto comprado: " + produto);
            System.out.println("Valor: R$" + valor);
            System.out.println("Categoria: Intermediário.");
        }else{
            System.out.println("Nome do produto comprado: " + produto);
            System.out.println("Valor: R$" + valor);
            System.out.println("Categoria: Econômico.");
        }
    }
}
