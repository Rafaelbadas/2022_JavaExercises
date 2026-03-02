//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex3 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		double maca = 1.30;
		int quant = ler.nextInt();
		double total = 0;
		if(quant < 12){
			total = maca * quant;
		}
		else{
			maca = 1.00;
			total = maca * quant;
		}
		System.out.println("R$"+total);
	}
}

