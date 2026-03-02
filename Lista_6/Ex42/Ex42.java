//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex42 {
	public static void main (String[] args) {
		System.out.println("Digite um valor para ver seu fatorial: ");
		int fatorial = 1;
		for(int i = 1;i <= 10;i++){
			fatorial *= i;
			System.out.printf("%d! = %d ", i, fatorial);
		}
	}
}

