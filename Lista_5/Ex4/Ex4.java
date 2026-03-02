//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex4 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite as notas das duas avaliações");
		int nota1 = ler.nextInt();
		int nota2 = ler.nextInt();
		int total = (nota1 + nota2) / 2;
		if(total < 6){
			System.out.println("Reprovado!");
		}
		else{
			System.out.println("Aprovado!");
		}
		
	}
}

