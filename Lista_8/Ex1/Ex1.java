//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex1 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int[] a = new int[15];
		for(int i =0;i<a.length;i++){
			System.out.println("Digite o valor para a posição " + (i+1) + ": ");
			a[i] = ler.nextInt();
		}
		for(int i =0;i<a.length;i++){
			System.out.println("O valor " + a[i] + " esta na posição " + (i+1));
		}
	}
}

