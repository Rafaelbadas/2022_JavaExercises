//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex10 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int soma = 0;
		System.out.println("Digite dez números: ");
		for(int i=1;i<=10;i++){
			int n = ler.nextInt();
			soma+=n;
		}
		soma = soma/10;
		System.out.println("A média aritmética dos números é: " + soma);
	}
}

