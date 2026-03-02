//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class ADivisivelPorB {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite um valor de 0 a 1000, e outro para dividir de 0 a 20, respectivamente: ");
		int a = ler.nextInt();
		if(a < 0 || a > 1000){
			System.out.println("Valor invalido");
			System.exit(0);
		}
		int b = ler.nextInt();
		if(b < 0 || b > 20){
			System.out.println("Valor invalido");
		}
		else{
			if(a % b == 0){
				System.out.println("É divisivel");
			}
			else{
				System.out.println("Não é divisivel");
			}
		}
	}
}

