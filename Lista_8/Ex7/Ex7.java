//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex7 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o valor de posições: ");
		int[] a = new int[ler.nextInt()];
		int maior = 0;
		int menor = 0;
		boolean passe = true;
		if(a.length <= 15){
			for(int i =0;i<a.length;i++){
				System.out.println("Digite o valor para o vetor a na posição " + (i+1) + ": ");
				a[i] = ler.nextInt();
				if(passe == true) menor = a[i]; passe = false;
				maior = Math.max(a[i],maior);
				menor = Math.min(a[i],menor);
			}
			for(int i=0;i<a.length;i++){
				System.out.println("O valor " + a[i] +  " esta na posição " + (i) + "\nO maior valor é: " + maior + "\nE o menor: " + menor);
			}
		}
		else{
			System.out.println("Valor incorreto de posições!");
		}
	}
}

