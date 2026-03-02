//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex4 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o limite do for: ");
		int n = ler.nextInt();
		for(int i=1;i<=n;i++){
			System.out.println(i);
		}
	}
}

