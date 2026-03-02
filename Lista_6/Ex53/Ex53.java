//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex53 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int aux = 0;
		int num1 = 0;
		int num2 = 1;
		do{
			System.out.printf("%d ", num1 + num2);
			aux = num2;
			num2 += num1;
			num1 = aux;
		}while((num1+num2) <=250);
	}
}

