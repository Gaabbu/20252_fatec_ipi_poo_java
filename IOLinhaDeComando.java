import java.util.Scanner;

public class IOLinhaDeComando{
    public static void main(String... args){
        //declaração de variavéis
        int a, b;
        int resultado;
        Scanner leitor = new Scanner(System.in); //Variável de referência
        //entrada
        System.out.println("Digite o primeiro valor:");
        a = leitor.nextInt(); //Chamada bloqueante
        System.out.println("Digite o segundo valor");
        b = leitor.nextInt();
        //processamento
        resultado = a + b;
        //saída
        System.out.printf("%d + %d = %d\n", a, b, resultado);
    }
}