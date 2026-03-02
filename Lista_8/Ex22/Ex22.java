//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex22{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in), lerString = new Scanner(System.in);
		int N = 0;
		do{
			System.out.print("Digite a quantidade N menor ou igual a 20 de elementos no vetor AC:\t");
			N = ler.nextInt();
			if(N > 20){
				System.out.println("Valor invalido. ");
			}
		} while(N > 20);
		String[] AC = new String[N];
		System.out.print("Digite o numero maximo para o tamanho dos elementos:\t");
		int sizeMax = ler.nextInt();
		for(int i = 0;i < AC.length;i++){
			do{
				System.out.print("Digite o elemento na posicao " + (i + 1) + " do vetor AC:\t");
				AC[i] = lerString.nextLine();
				if(AC[i].length() > sizeMax){
					System.out.println("Valor invalido. ");
				}
			} while(AC[i].length() > sizeMax);
		}
		System.out.println("Os elementos do vetor AC sao:");
		for(int i = 0;i < AC.length;i++){
			System.out.print(" " + AC[i]);
		}
	}
}
