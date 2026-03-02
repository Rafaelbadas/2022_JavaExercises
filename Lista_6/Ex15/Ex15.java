//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex15 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int soma = 0;
		System.out.println("Digite o ínicio e limite do for: ");
		int num1 = ler.nextInt();
		int num2 = ler.nextInt();
		if(num1 > num2){
			for(int i=num1;i>=num2;i--){
				soma+=i;
			}
		}
		else{
			for(int i=num1;i<=num2;i++){
				soma+=i;
			}
		}
		System.out.println("A soma dos números lidos é: " + soma);
	}
}

