//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex16 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite a quantidade de valores da sequênciade Fibonacci: ");
		int vqnt = ler.nextInt();
		if(vqnt > 20){
			vqnt = 20;
			System.out.println("Valor definido a 20 por estar acima do mesmo");
		}
		int[] v = new int[vqnt];
		int a = 0;
		int b = 1;
		for (int i = 0; i<v.length; i++)
		{
			v[i] = a;System.out.println(i);
			if(i!=(v.length-1)){i++; v[i] = b;}
			a = a+b;
			b = b+a;
		}
		for (int i = 0; i <v.length; i++)
		{
			System.out.print(v[i] + " | ");
		}
	}
}

