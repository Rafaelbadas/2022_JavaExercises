//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex16 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int soma = 0;
		int divid = 0;
		for(int i=15;i<=100;i++){
			soma+=i;
			divid++;
		}
		int total = soma/divid;
		System.out.println("A média aritmética dos números lidos é: " + total);
	}
}

