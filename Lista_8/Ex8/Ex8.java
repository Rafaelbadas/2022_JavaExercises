//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex8 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite 5 valores: ");
		int[] a = new int[5];
		int soma = 0;
		boolean passe = true;
		for(int i =0;i<a.length;i++){
			a[i] = ler.nextInt();
			if(a[i]%2==1){
				soma+=a[i];
			}
		}
		if(soma == 0){
			System.out.println("Não há números ímpares");
		}
		else{
			System.out.println("O resultado da soma dos números ímpares: " + soma);
		}
	}
}

