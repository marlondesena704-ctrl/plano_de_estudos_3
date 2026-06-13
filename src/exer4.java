import java.util.Scanner;

public class exer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Está fazendo quantos graus celsius em Blumenau? ");
        double temp = sc.nextDouble();

        System.out.println(new String(new char[50]).replace("\0", "\n"));

        if(temp>=26){
            System.out.println("Temperatura: " + temp + "° Celsius");
            System.out.println("O clima está QUENTE.");
        }else if(temp>=19){
            System.out.println("Temperatura: " + temp + "° Celsius");
            System.out.println("O clima está AGRADÁVEL.");
        }else{
            System.out.println("Temperatura: " + temp + "° Celsius");
            System.out.println("O clima está FRIO.");
        }
        sc.close();
    }
}
