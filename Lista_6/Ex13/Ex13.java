//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex13 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int soma = 0;
		System.out.println("Digite dez números: ");
		for(int i=1;i<=10;i++){
			int n = ler.nextInt();
			if(n < 40){
			soma+=n;
			}
		}
		System.out.println("A soma dos números lidos é: " + soma);
	}
}

