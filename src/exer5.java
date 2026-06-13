import java.util.Scanner;

public class exer5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome do cliente: ");
        String cliente = sc.nextLine();

        System.out.println("Informe o valor da compra: ");
        double compra = sc.nextDouble();

        System.out.println(new String(new char[50]).replace("\0","\n"));

        if(compra>=500){
            int multi = (int) compra/500;
            double desc = multi*25;
            double valorFinal = compra-desc;
            System.out.println("Valor da compra: R$" + compra);
            System.out.println("Desconto: R$" + desc);
            System.out.println("Valor final: R$" + valorFinal);

        }else{
            System.out.println("Valor da compra: R$" + compra);
            System.out.println("Sem desconto.");
            System.out.println("Valor final: R$" + compra);
        }
        sc.close();
    }
}
