//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex5 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o valor de posições: ");
		int[] a = new int[ler.nextInt()];
		int[] b = new int[a.length];
		int[] soma = new int[a.length];
		if(a.length <= 15){
			for(int i =0;i<a.length;i++){
				System.out.println("Digite o valor para o vetor a na posição " + (i+1) + ": ");
				a[i] = ler.nextInt();
				System.out.println("Digite o valor para o vetor b na posição " + (i+1) + ": ");
				b[i] = ler.nextInt();
				soma[i] = a[i] + b[i];
			}
			for(int i=0;i<a.length;i++){
				System.out.println("O valor " + a[i] + " no vetor a esta na posição " + (i+1));
				System.out.println("O valor " + b[i] + " no vetor b esta na posição " + (i+1));
				System.out.println("O valor " + soma[i] + " no vetor de soma esta na posição " + (i+1));
			}
		}
		else{
			System.out.println("Valor incorreto de posições!");
		}
	}
}

