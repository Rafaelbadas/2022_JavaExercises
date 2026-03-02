//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex49 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma quantidade de sequência de termos primos: ");
		int quantpri = ler.nextInt();
		int[] numsprimo = new int[quantpri];
		int quantcont = 1;
		boolean primo = true;
		System.out.print("Números Primos: ");
		for(int j = 2; quantcont<=quantpri; j++){
			for(int i = 2;i < j;i++){
				if(j % i == 0){
					primo = false;
				}
			}
			if(primo == true){
				numsprimo[quantcont-1] = j;
				quantcont++;
			}
			primo = true;
		}
		for(int j = numsprimo.length - 1;j >=0;j--){
			System.out.printf("%d ", numsprimo[j]);
		}
	}
}
