//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex15 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite a quantidade do vetor p: ");
		int pqnt = ler.nextInt();
		if(pqnt > 10){
			pqnt = 10;
			System.out.println("Valor definido a 10 por estar acima do mesmo");
		}
		int[] p = new int[pqnt];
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
		System.out.println("Digite a quantidade do vetor q: ");
		int qqnt = ler.nextInt();
		if(qqnt > 15){
			qqnt = 15;
			System.out.println("Valor definido a 15 por estar acima do mesmo");
		}
		int[] q = new int[qqnt];
		for(int i =0;i<q.length;i++){
			System.out.println("Digite o " + (i+1) + " valor para o vetor q: ");
			q[i] = ler.nextInt();
		}
		System.out.print("Vetor q: ");
		for (int i=0;i<q.length;i++){
			System.out.print(q[i] + " | ");
		}
		System.out.print("\n");
		int r[] = new int[(p.length+q.length)];
		int pso =0,qso =0;
		for(int i =0;i<=r.length-1;i++){
			if(pso<p.length){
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

