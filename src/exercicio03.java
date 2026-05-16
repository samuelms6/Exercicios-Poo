//Leia 1 valor inteiro N, que representa o número de casos de teste que vem a seguir. Cada caso de teste consiste
//de 3 valores reais, cada um deles com uma casa decimal. Apresente a média ponderada para cada um destes
//conjuntos de 3 valores, sendo que o primeiro valor tem peso 2, o segundo valor tem peso 3 e o terceiro valor tem
//peso 5.

import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.Locale;

public class exercicio03 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite qual quantidade de casos: ");
        int numCasos = sc.nextInt();
        float teste1 = 0.0f;
        float teste2 = 0.0f;
        float teste3 = 0.0f;
        for (int i = 1; i <= numCasos; i++){
            System.out.println("\nCASO "+i);
            System.out.print("Digite o 1º número com uma casa decimal: ");
            teste1  = sc.nextFloat();
            System.out.print("Digite o 2º número com uma casa decimal: ");
            teste2 = sc.nextFloat();
            System.out.print("Digite o 3º número com uma casa decimal: ");
            teste3 =  sc.nextFloat();

            float media = ((teste1 * 2) + (teste2 * 3) + (teste3 * 5)) / (2 + 3 + 5);
            System.out.println("Média Ponderada: "+ String.format("%.1f%n", media) );
        }

        sc.close();
    }
}
