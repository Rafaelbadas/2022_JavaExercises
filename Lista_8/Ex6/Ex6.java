//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex6 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o valor de posições: ");
		int[] a = new int[ler.nextInt()];
		int[] b = new int[a.length];
		boolean[] funfa = new boolean[a.length];
		if(a.length <= 15){
			for(int i =0;i<a.length;i++){
				System.out.println("Digite o valor para o vetor a na posição " + (i+1) + ": ");
				a[i] = ler.nextInt();
				System.out.println("Digite o valor para o vetor b na posição " + (i+1) + ": ");
				b[i] = ler.nextInt();
				if(a[i] == b[i]){
					funfa[i] = true;
				}
			}
			for(int i=0;i<a.length;i++){
				System.out.println("O valor " + a[i] + " no vetor a e o valor " + b[i] + " no vetor b estão na posição " + (i));
				System.out.println( (funfa[i] == true) ? "Os valores são iguais!" : "Não são iguais.");
			}
		}
		else{
			System.out.println("Valor incorreto de posições!");
		}
	}
}

