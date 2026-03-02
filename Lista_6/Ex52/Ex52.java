//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex52 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite um número para verficar se pertence a lista de Fibonacci: ");
		int numdig = ler.nextInt();
		int aux = 0;
		int num1 = 0;
		int num2 = 1;
		boolean fibonaci = false;
		for(int i = 1;i<= numdig;i++){
			if(num1 + num2 == numdig){
				fibonaci = true;
			}
			
			aux = num2;
			num2 += num1;
			num1 = aux;
		}
		System.out.printf( "O número digitado" + ((fibonaci == true) ? " é da sequência fibonnaci" : " não é da sequência fibonacci"));
	}
}

