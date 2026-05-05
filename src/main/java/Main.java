

import java.util.Scanner;

public class Main {

    static int n;
    static int fat = 1;
    
    public static void fatorial (){
        for (int i=1; i<=n; i++){
            fat = fat * i;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        //Entrada
        System.out.println("Digite o valor de n: ");
        n = sc.nextInt();
        //Processamento
        fatorial();
        //Saída
        System.out.println("O fatorial de " + n + " é " + fat);
    }
}
