//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex11 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int soma = 0;
		System.out.println("Quantos alunos há na sala? ");
		int aluns = ler.nextInt();
		for(int i=1;i<=aluns;i++){
			int n = ler.nextInt();
			soma+=n;
		}
		soma = soma/aluns;
		System.out.println("A média aritmética dos alunos é: " + soma);
	}
}

