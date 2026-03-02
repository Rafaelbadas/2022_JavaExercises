//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex4 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o valor de posições: ");
		int[] a = new int[ler.nextInt()];
		while(a.length > 20){
			System.out.println("Valor incorreto de posições!");
			System.out.println("Digite um valor correto de posições: ");
			a = new int[ler.nextInt()];
		}
		if(a.length <= 20){
			for(int i =0;i<a.length;i++){
				System.out.println("Digite o valor para a posição " + (i+1) + ": ");
				a[i] = ler.nextInt();
			}
			for(int i=0;i<a.length;i++){
				System.out.println("O valor " + a[i] + " esta na posição " + (i+1));
			}
		}
	}
}

