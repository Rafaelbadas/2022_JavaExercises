//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex23{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		int aux = 0;
		int[] AD = new int[10];
		for(int i = 0;i < 10;i++){
			System.out.print("Digite o elemento " + i + " do vetor AD: ");
			AD[i] = ler.nextInt();
		}
		for(int i = 0;i < 10;i++){
			for(int j = 0;j < 10;j++){
				if(AD[i] < AD[j] && AD[i] % 2 == 0 && AD[j] % 2 == 0){
					aux = AD[j];
					AD[j] = AD[i];
					AD[i] = aux;
				}
			}
		}
		System.out.print("Os elementos do vetor AD na ordem crescente é");
		for(int i = 0;i < 10;i++){
			System.out.print(" " + AD[i]);
		}
	}
}	
