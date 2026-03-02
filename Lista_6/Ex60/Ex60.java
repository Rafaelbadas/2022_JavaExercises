//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex60 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite os dois primeiros termos: ");
		int num1 = ler.nextInt();
		int num2 = ler.nextInt();
		int aux = 0;
		boolean pert = false;
		if(num1 > num2){
			aux = num2;
			num2 = num1;
			num1 = aux;
			aux = 0;
		}
		System.out.println("Digite um número para verificar se pertenca a sequência de Ricci: ");
		int numran = ler.nextInt();
		do{
			System.out.printf("%d ", num1 + num2);
			if(numran == (num1 + num2)){
				pert = true;
			}
			aux = num2;
			num2 += num1;
			num1 = aux;
		}while(num2 <= numran);
		if(pert == true){
			System.out.println("\n" + numran + " pertence a esta sequência de Ricci.");
		}
		else{
			System.out.println("\n"+ numran + " não pertence a esta sequência de Ricci.");
		}
	}
}

