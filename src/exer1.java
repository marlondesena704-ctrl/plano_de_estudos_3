import java.util.Scanner;

public class exer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome do aluno: ");
        String nome = sc.nextLine();

        System.out.println("Informe a primeira nota:  ");
        double n1 = sc.nextDouble();

        System.out.println("Informe a segunda nota: ");
        double n2 = sc.nextDouble();

        System.out.println("Informe a terceira nota: ");
        double n3 = sc.nextDouble();

        double media = (n1+n2+n3)/3;

        if(media>=9){
            System.out.println("Aluno: " + nome);
            System.out.printf("Média: %.2f\n" ,media);
            System.out.println("Conceito A");
        }else if(media>=7 ){
            System.out.println("Aluno: " + nome);
            System.out.printf("Média: %.2f\n" ,media);
            System.out.println("Conceito: B");
        }else if(media>=5 ){
            System.out.println("Aluno: " + nome);
            System.out.printf("Média: %.2f\n" ,media);
            System.out.println("Conceito: C");
        }else{
            System.out.println("Aluno: " + nome);
            System.out.printf("Média: %.2f\n" ,media);
            System.out.println("Conceito: D");
        }
        sc.close();


    }
}
