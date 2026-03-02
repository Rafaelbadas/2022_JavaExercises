//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex28 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int quant =10;
		int extra =0;
		for(int i=1;i<=10;i++){
			System.out.print(i + ", ");
			for(int j=2+extra;j<=quant;j++){
				
				System.out.print(j + " ");
			}
			extra++;
			System.out.print("\n");
		}
	}
}

