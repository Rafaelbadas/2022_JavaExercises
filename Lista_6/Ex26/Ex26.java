//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex26 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int quant =1;
		for(int i=1;i<=10;i++){
			System.out.print(i + ", ");
			for(int j=1;j<=quant;j++){
				System.out.print(j + " ");
			}
			quant++;
			System.out.print("\n");
		}
	}
}

