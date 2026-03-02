//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex58 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite os dois primeiros termos para gerar os 10 após eles: ");
		int num1 = ler.nextInt();
		int num2 = ler.nextInt();
		int aux = 0;
		if(num1 > num2){
			aux = num2;
			num2 = num1;
			num1 = aux;
			aux = 0;
		}
		for(int i = 1;i<= 10;i++){
			System.out.printf("%d ", num1 + num2);
			aux = num2;
			num2 += num1;
			num1 = aux;
		}
	}
}

