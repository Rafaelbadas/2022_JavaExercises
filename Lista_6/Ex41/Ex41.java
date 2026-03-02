//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex41 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite um valor para ver seu fatorial: ");
		int valor = ler.nextInt();
		int fatorial = 1;
		for(int i=valor;i>=1;i--){
			fatorial *= i;
			if(i == 1){
				System.out.print(i);
			}
			else{
				System.out.print(i + " * ");
			}
		}
		System.out.print(" = " + fatorial);
	}
}

