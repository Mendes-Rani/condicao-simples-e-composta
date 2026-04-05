import java.util.Scanner;

public class condicaoSimples {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        float n1 = teclado.nextFloat();

        System.out.println("Digite o segundo número: ");
        float n2 = teclado.nextFloat();

        float m = (n1+n2)/2;

        System.out.println("A média entre " + n1 + " e " + n2 + " é igual a " + m);

        if (m>9){
            System.out.print("Parabens");
        }

    }
}
