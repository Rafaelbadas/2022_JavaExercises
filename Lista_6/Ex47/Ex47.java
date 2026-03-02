//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex47 {
	public static void main (String[] args) {
		boolean primo = true;
		System.out.print("Números Primos: ");
		for(int j = 2; j<=100; j++){
			for(int i = 2;i < j;i++){
				if(j % i == 0){
					primo = false;
				}
			}
			System.out.printf((primo == true) ? " %d " : "", j);
			primo = true;
		}
	}
}

