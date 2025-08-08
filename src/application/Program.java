package application;
import entities.People;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // Define o formato de números para o padrão dos EUA (ponto como separador decimal)
        Scanner sc = new Scanner(System.in); // Cria o objeto Scanner para entrada de dados

        System.out.print("Quantas pessoas serao digitadas? ");
        int n = sc.nextInt(); // Lê a quantidade de pessoas
        People[] vect = new People[n]; // Cria um vetor de objetos da classe People

        for ( int i=0; i < n; i++ ) {
            System.out.println("dados da " + (i + 1 )+ " pessoa: ");
            sc.nextLine(); // Consome a quebra de linha pendente
            System.out.print("nome: ");
            String name = sc.nextLine(); // Lê o nome
            System.out.print("Idade: ");
            int age = sc.nextInt(); // Lê a idade
            System.out.print("Altura: ");
            double height = sc.nextDouble(); // Lê a altura

            vect[i] = new People(name, age, height); // Instancia um objeto People e armazena no vetor
        }

        double sum = 0.0;
        for (int i=0; i < n; i++){
            sum += vect[i].getHeight(); // Soma as alturas
        }
        double media = sum / n; // Calcula a média das alturas

        System.out.printf("Altura media: %.2f%n", media); // Exibe a altura média com 2 casas decimais

        double sumAge = 0;
        for (int i=0; i < n; i++){
            if (vect[i].getAge() < 16){ // Verifica se a idade é menor que 16
                sumAge++; // Conta as pessoas com menos de 16 anos
            }
        }

        double porc = sumAge / n * 100; // Calcula a porcentagem de pessoas com menos de 16

        System.out.printf("Pessoas com menos de 16 anos: %.2f%%%n", porc); // Exibe a porcentagem

        for (int i=0; i < n; i++){
            if (vect[i].getAge() < 16){
                System.out.println(vect[i].getName()); // Exibe o nome de quem tem menos de 16 anos
            }

        sc.close(); // fecha o Scanner
        }
    }
}