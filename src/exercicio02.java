import java.util.Scanner;

public class exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int contador = 0;
        int tabuada;
        int resposta = 1;

        while (resposta == 1) {
            System.out.print("Informe um numero: ");
            numero = sc.nextInt();
            contador = 0;
            while (contador <= 10) {
                tabuada = numero * contador;
                System.out.println(numero + "x" + contador + " = " + tabuada);
                contador = contador + 1;

            }
            System.out.println("Digite 1 se dejesa uma nova tabuada ou 0 para finalizar: ");
            resposta = sc.nextInt();
        }

    }
}
