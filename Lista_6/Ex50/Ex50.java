//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex50 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o termo inicial: ");
		int termini = ler.nextInt();
		System.out.println("Digite uma quantidade de sequência de termos primos: ");
		int quantpri = ler.nextInt();
		int quantcont = 1;
		boolean primo = true;
		System.out.print("Números Primos: ");
		for(int j = termini; quantcont<=quantpri; j++){
			for(int i = 2;i < j;i++){
				if(j % i == 0){
					primo = false;
				}
			}
			if(primo == true){
				System.out.printf("%d ", j);
				quantcont++;
			}
			primo = true;	
		}
	}
}
