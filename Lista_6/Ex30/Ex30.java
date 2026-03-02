//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex30 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int quant =1;
		int alterna = 1;
		for(int i=1;i<=10;i++){
			System.out.print(i + ", ");
			for(int j=1;j<=i*2;j++){
				if(j%2 == alterna){
				System.out.print(j + " ");
				}
			}
			if(alterna ==0){
				alterna =1;
			}
			else{
				alterna =0;
			}
			System.out.print("\n");
		}
	}
}

