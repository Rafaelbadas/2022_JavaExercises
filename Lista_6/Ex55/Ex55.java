//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex55 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite um número inteiro para verificar a perfeição de tal numeração: ");
		int quant = ler.nextInt();
		int divisoma = 0;
		for(int i = 1;i<= quant/2;i++){
			if(quant % i == 0){
				divisoma += i;
			}
		}
		System.out.println("O número digitado " + ((quant == divisoma)? "é" : "não é") + " perfeito.");
	}
}

