//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex46 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite um numero inteiro: ");
		int num = ler.nextInt();
		boolean primo = true;
		if(num < 0){
			num = -num;
		}
		if(num == 0 || num == 1){
			primo = false;
		}
		else{
			for(int i = 2;i < num;i++){
				if(num % i == 0){
					primo = false;
				}
			}
		}
		System.out.print("O numero digitado" + ((primo == false) ? " não " : " ") + "é primo");
	}
}

