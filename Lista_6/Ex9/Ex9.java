//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex9 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int interv = 0;
		int fora = 0;
		System.out.println("Digite dez números: ");
		for(int i=1;i<=10;i++){
			int n = ler.nextInt();
			if(n >= 10 && n<=20){
				interv++;
			}
			else{
				fora++;
			}
		}
		System.out.println("Estão " + interv + " dentro do intervalo e " + fora + " fora do intervalo.");
	}
}

