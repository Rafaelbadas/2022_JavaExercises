//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex6 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite dois valores");
		int num1 = ler.nextInt();
		int num2 = ler.nextInt();
		if(num1 > num2){
			System.out.println(num1 + " é maior que " + num2);
		}
		else{
			System.out.println(num2 + " é maior que " + num1);
		}
	}
}

