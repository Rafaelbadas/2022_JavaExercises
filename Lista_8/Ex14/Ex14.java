//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex14 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int[] p = new int[10];
		for (int i = 0; i<p.length; i++)
		{
			System.out.println("Digite o " + (i+1) + " valor para o vetor p: ");
			p[i] = ler.nextInt();

		}
		System.out.print("Vetor p: ");
		for (int i=0;i<p.length;i++){
			System.out.print(p[i] + " | ");
		}
		System.out.print("\n");
		int[] q = new int[15];
		for(int i =0;i<q.length;i++){
			System.out.println("Digite o " + (i+1) + " valor para o vetor q: ");
			q[i] = ler.nextInt();
		}
		System.out.print("Vetor q: ");
		for (int i=0;i<q.length;i++){
			System.out.print(q[i] + " | ");
		}
		System.out.print("\n");
		int r[] = new int[25];
		int pso =0,qso =0;
		for(int i =0;i<=r.length-1;i++){
			if(pso<10){
				if(i%2==0){
					r[i] = p[pso];
					pso++;
				}
				else{
					r[i] = q[qso];
					qso++;
				}
			}
			else{
				r[i] = q[qso];
				qso++;
			}
			
		}
		System.out.print("Vetor r: ");
		for (int i = 0; i < r.length; i++)
		{
			System.out.print(r[i] + " | ");
		}
	}
}

