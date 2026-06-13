import java.util.Scanner;

public class exer2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome da pessoa: ");
        String nome = sc.nextLine();

        System.out.println("Informe a idade de " + nome);
        int idade = sc.nextInt();

        if(idade>=59){
            System.out.println("Nome: " + nome);
            System.out.println("Idade: " + idade);
            System.out.println("Categoria: Idoso.");
        }else if(idade>=18){
            System.out.println("Nome: " + nome);
            System.out.println("Idade: " + idade);
            System.out.println("Categoria: Adulto.");
        }else if(idade>=12){
            System.out.println("Nome: " + nome);
            System.out.println("Idade: " + idade);
            System.out.println("Categoria: Adolescente.");
        }else{
            System.out.println("Nome: " + nome);
            System.out.println("Idade: " + idade);
            System.out.println("Categoria: Criança.");
        }
        sc.close();
    }
}
