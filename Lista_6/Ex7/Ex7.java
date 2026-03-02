//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex7 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o limite do for: ");
		int n = ler.nextInt();
		while(n<=0 || n > 10){
		System.out.println("Digite um número maior que 0: ");
		n = ler.nextInt();			
		}
		for(int i=1;i<=10;i++){
			System.out.println(i*n);
		}
	}
}

