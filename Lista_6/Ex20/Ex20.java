//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex20 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int alea = 0;
		int maior = 0;
		int menor = 100;
		for(int i=1;i<=100;i++){
			alea = (int)(Math.random()*101);
			System.out.println(alea);
			if(maior <= alea){
				maior = alea;
			}
			if(menor > alea){
				menor = alea;
			}
		}
		System.out.println("O maior número é: " + maior + "\nO menor número é: " + menor);
	}
}

