//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex25{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		int aux = 0;
		int[] AF = new int[10];
		for(int i = 0;i < 10;i++){
			System.out.print("Digite o elemento " + i + " do vetor AF: ");
			AF[i] = ler.nextInt();
		}
		for(int i = 0;i < 10;i++){
			for(int j = 0;j < 10;j++){
				if(AF[i] > AF[j] && AF[i] % 2 == 0 && AF[j] % 2 == 0){
					aux = AF[j];
					AF[j] = AF[i];
					AF[i] = aux;
				}
				else if(AF[i] < AF[j] && AF[i] % 2 == 1 && AF[j] % 2 == 1){
					aux = AF[j];
					AF[j] = AF[i];
					AF[i] = aux;
				}
			}
		}
		System.out.print("Os elementos do vetor AF, com os valores pares em ordem decrescente e os ímpares em ordem crescente, são");
		for(int i = 0;i < 10;i++){
			System.out.print(" " + AF[i]);
		}
	}
}
