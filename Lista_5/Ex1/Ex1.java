//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex1 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int valor = ler.nextInt();
		if(valor <= 10){
			System.out.println("NÃO É MAIOR QUE 10!)");
		}
		else{
			System.out.println("É MAIOR QUE 10!");
		}
	}
}

