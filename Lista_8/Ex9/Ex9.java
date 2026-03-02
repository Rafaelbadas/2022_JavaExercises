//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex9 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite 5 valores: ");
		int[] g = new int[5];
		int[] h = new int[0];
		int sos = 0;
		for (int i = 0; i<g.length; i++)
		{
			g[i] = ler.nextInt();
			if(g[i]%2==0){
				sos++;
			}
		}
		h = new int[sos];
		sos = 0;
		for(int i =0;i<g.length;i++){
			if(g[i]%2==0){
				h[sos]=g[i];
				sos++;
			}
		}
		if(h.length == 0){
			System.out.println("Não há números pares");
		}
		else{
			for (int i = 0; i < h.length; i++)
			{
				System.out.println("O resultado da soma dos números ímpares: " + h[i]);
			}
		}
	}
}

