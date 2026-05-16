//Leia um valor inteiro N. Este valor será a quantidade de valores inteiros X que serão lidos em seguida.
//Mostre quantos destes valores X estão dentro do intervalo [10,20] e quantos estão fora do intervalo, mostrando
//essas informações conforme exemplo (use a palavra "in" para dentro do intervalo, e "out" para fora do intervalo).

import java.util.Scanner;

public class exercicio02 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números serão digitados: ");
        int quantInt = sc.nextInt();

        int x = 0;
        int in = 0;
        int out = 0;
        for (int i = 1; i <= quantInt; i++){
            System.out.print("Digite um número: ");
            x = sc.nextInt();

            if (x >= 10 && x <= 20){
                in += 1;
            } else {
                out += 1;
            }

        }
        System.out.println();
        System.out.println(in + " in.");
        System.out.println(out + " out.");

        sc.close();
    }
}
