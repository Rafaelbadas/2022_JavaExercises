//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class AprovadoReprovado {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite sua nota");
		int nota = ler.nextInt();
		if(nota < 0 || nota > 10){
			System.out.println("Valor invalido");
		}
		else{
			if(nota < 6){
				System.out.println("Reprovado");
			}
			else{
				System.out.println("Aprovado");
			}
		}
	}
}

