import java.util.Scanner;

public class exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numeros;
        int contador = 1;
        int maiornumero = Integer.MIN_VALUE;

        while (contador <= 5){
            System.out.print("Numero: ");
            numeros = sc.nextInt();
            if (numeros > maiornumero ){
                maiornumero = numeros;
            }
            contador = contador + 1;
        }
        System.out.print("Maior numero é: " + maiornumero);



    }
}
