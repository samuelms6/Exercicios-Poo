//Ler um valor N. Calcular e escrever seu respectivo fatorial. Fatorial de N = N * (N-1) * (N-2) * (N-3) * ... * 1.
//Lembrando que, por definição, fatorial de 0 é 1.

import java.util.Scanner;

public class exercicio05 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número para descobrir seu fatorial: ");
        int num = sc.nextInt();
        int fat = 0;

        for (int i = 0; i < num; i++){
            fat = (num * i) + fat;
        }
        if (num == 1){
            fat = 1;
        } else if (num == 0) {
            fat = 1;
        }
        System.out.printf("O fatorial de " + num + " é: " + fat);
    }
}
