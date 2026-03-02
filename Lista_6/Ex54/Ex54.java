//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex54 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite os termo de ínicio e fim: ");
		int termini = ler.nextInt();
		int termfim = ler.nextInt();
		int contini = 0;
		int contfim = 1;
		int aux = 0;
		int num1 = 0;
		int num2 = 1;
		do{
			if(contini >= termini){
				System.out.printf("%d ", num1 + num2);
			}
			contini++;
			aux = num2;
			num2 += num1;
			num1 = aux;
			contfim++;
		}while(contfim <= termfim);
	}
}
