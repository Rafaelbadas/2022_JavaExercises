//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex44 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite a sequencia de termos fatoriais: ");
		int quant = ler.nextInt();
		int fatorial = 1;
		for(int i = 1;i <= quant;i++){
			fatorial *= i;
			System.out.print(fatorial + " ");
		}
	}
}

