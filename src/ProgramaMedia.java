/** Programa para calcular a média entre dois números e verificar se a média é maior que 9.
 * @RaniMendes
 * Utilizando condição simples, o programa lê dois números do usuário, calcula a média e exibe o resultado. Se a média for maior que 9, o programa parabeniza o usuário.
 */


import java.util.Scanner;

public class ProgramaMedia {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in); //cria um objeto Scanner chamado teclado para ler a entrada do usuário a partir do console
        System.out.println("Digite o primeiro número: ");
        float n1 = teclado.nextFloat(); //lê um número do tipo float digitado pelo usuário e armazena na variável n1

        System.out.println("Digite o segundo número: ");
        float n2 = teclado.nextFloat(); //lê outro número do tipo float digitado pelo usuário e armazena na variável n2

        float m = (n1+n2)/2; //calcula a média dos dois números digitados pelo usuário, somando n1 e n2 e dividindo o resultado por 2, e armazena o valor da média na variável m

        System.out.println("A média entre " + n1 + " e " + n2 + " é igual a " + m);

        if (m>9){ //verifica se a média calculada é maior que 9, utilizando uma estrutura condicional if. Se a condição for verdadeira, o bloco de código dentro do if será executado, imprimindo a mensagem "Parabéns" no console.
            System.out.print("Parabéns");
        }
    }
}
