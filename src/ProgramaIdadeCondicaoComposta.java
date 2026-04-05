/** Programa para calcular a idade de uma pessoa com base no ano de nascimento e determinar se ela é maior ou menor de idade, utilizando uma estrutura condicional composta (if-else).
 * @RaniMendes
 */

import java.time.LocalDate;
import java.util.Scanner;

public class ProgramaIdadeCondicaoComposta {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in); //cria um objeto Scanner chamado teclado para ler a entrada do usuário a partir do console

        LocalDate dataAtual = LocalDate.now(); //obtém a data atual do sistema e armazena na variável dataAtual
        int anoAtual = dataAtual.getYear(); //extrai o ano da data atual e armazena na variável anoAtual

        System.out.print("Digite seu ano de nascimento: ");
        int anoNasc = teclado.nextInt(); //lê um número inteiro digitado pelo usuário e armazena na variável anoNasc

        int idade = anoAtual - anoNasc;

        if(idade>=18){ //verifica se a idade calculada é maior ou igual a 18, utilizando uma estrutura condicional if. Se a condição for verdadeira, o bloco de código dentro do if será executado, imprimindo a mensagem "Você é maior de idade!" seguida da idade calculada no console. Caso contrário, o bloco de código dentro do else será executado, imprimindo a mensagem "Você é menor de idade!" seguida da idade calculada no console.
            System.out.print("Você é maior de idade! " + idade + " anos!"); //imprime a mensagem "Você é maior de idade!" seguida da idade calculada no console, caso a condição do if seja verdadeira, ou seja, se a idade for maior ou igual a 18 anos.
        } else {
            System.out.print("Você é menor de idade! " + idade + " anos!"); //imprime a mensagem "Você é menor de idade!" seguida da idade calculada no console, caso a condição do if seja falsa, ou seja, se a idade for menor que
        }

    }
}
