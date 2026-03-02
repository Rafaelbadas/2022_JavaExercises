//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex19{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		int[] Z = new int[10];
		int aux = 0;
		for(int i = 0;i < 10;i++){
			System.out.print("Digite o elemento " + i + " do vetor Z: ");
			Z[i] = ler.nextInt();
		}
		for(int i = 0;i < 10;i++){
			for(int j = 0;j < 10;j++){
				if(Z[i] < Z[j]){
					aux = Z[j];
					Z[j] = Z[i];
					Z[i] = aux;
				}
			}
		}
		System.out.print("Os elementos do vetor Z, em ordem crescente, sao:");
		for(int i = 0;i < 10;i++){
			System.out.print(" " + Z[i]);
		}
	}
}
