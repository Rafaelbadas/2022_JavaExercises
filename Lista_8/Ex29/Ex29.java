//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex29{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		int quantposic = 0, attempt = 0, posicelement = -1;
		while(quantposic < 10){
			System.out.print("Digite o numero maior ou igual a 10 posicoes que o vetor AJ tem: ");
			quantposic = ler.nextInt();
			if(quantposic < 10){
				System.out.print("Valor invalido. ");
			}
		}
		int[] AJ = new int[quantposic];
		for(int i = 0;i < quantposic;i++){
			AJ[i] = (int) (Math.random() * 50);
		}
		System.out.print("Tente adivinhar um dos numeros no vetor AJ gerado em ate 10 tentativas!\n");
		for(int i = 0;(i < 10) && (posicelement == -1);i++){
			System.out.print("Tentativa " + (i + 1) + ": ");
			attempt = ler.nextInt();
			for(int j = 0;j < quantposic;j++){
				if(attempt == AJ[j]){
					posicelement = j;
				}
			}
			if(posicelement >= 0){
				System.out.print("Voce acertou! Este numero estava na posicao " + posicelement + " do vetor");
			}
			else if(posicelement == -1 && i != 9){
				System.out.print("Errou, tente novamente!\n");
			}
		}
		if(posicelement == -1){
			System.out.print("Voce perdeu, boa sorte na proxima");
		}
	}
}
