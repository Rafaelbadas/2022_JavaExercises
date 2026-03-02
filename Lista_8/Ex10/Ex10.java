//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex10 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int[] pa = new int[5];
		int[] pb = new int[5];
		for (int i = 0; i<pa.length; i++)
		{
			System.out.println("Digite o " + (i+1) + " valor para o vetor pa: ");
			pa[i] = ler.nextInt();
			System.out.println("Digite o " + (i+1) + " valor para o vetor pb: ");
			pb[i] = ler.nextInt();
		}
		int pc[] = new int[10];
		for(int i =0;i<pa.length || i<pb.length;i++){
			pc[i] = pa[i];
			pc[i+5] = pb[i];
		}
		for (int i = 0; i < pc.length; i++)
		{
			System.out.println("A junção dos dois vetores: " + pc[i]);
		}
	}
}

