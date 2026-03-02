//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex2 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int num = ler.nextInt();
		if(num < 0){
			System.out.println("Número negativo");
		}
		else{
			System.out.println("Número positivo");
		}
	}
}

