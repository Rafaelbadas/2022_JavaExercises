//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex5 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o limite do for: ");
		int n = ler.nextInt();
		while(n<=0){
		System.out.println("Digite um número maior que 0: ");
		n = ler.nextInt();			
		}
		for(int i=1;i<=n;i++){
			System.out.println(i);
		}
	}
}

