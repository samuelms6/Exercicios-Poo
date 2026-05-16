//Fazer um programa para ler um número N. Depois leia N pares de números e mostre a divisão do primeiro pelo
//segundo. Se o denominador for igual a zero, mostrar a mensagem "divisao impossivel".

import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.Locale;

public class exercicio04 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos pares serão digitados: ");
        int qnt = sc.nextInt();

        for (int i = 1; i<=qnt; i++){
            System.out.print("\nDigite o primeiro número: ");
            int num1 = sc.nextInt();
            System.out.print("Digite o segundo número: ");
            int num2 = sc.nextInt();

            if (num1 == 0){
                System.out.println("Divisão impossível");
            } else if (num2 == 0){
                System.out.println("Não é possível dividir por zero.");
            } else {
                double div = (double) num1/num2;
                System.out.printf("O resultado da divisão é : " + "%.1f%n", div);
            }
        }
        sc.close();
    }
}
