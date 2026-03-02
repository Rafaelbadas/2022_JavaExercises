//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex56 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite um número inteiro para verificar a perfeição de tal numeração: ");
		for(int i = 2;i<= 900;i++){
			int divisoma = 0;
			for(int j=1;j<=i/2;j++){
				if(i % j == 0){
					divisoma += j;
				}
			}
			System.out.printf((i == divisoma)? "%d é perfeito\n" : "" ,i);
		}
	}
}

