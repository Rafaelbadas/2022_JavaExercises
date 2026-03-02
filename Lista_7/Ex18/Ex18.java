//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex18{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma sequência de bits: ");
		String sequen = ler.nextLine();
		int cont = 0;
		boolean verifi = true;
		for(int i = 0;i< sequen.length();i++){
			if(sequen.charAt(i) == '0' || sequen.charAt(i) == '1'){
				verifi = true;
				cont++;
			}
			else{
				verifi = false;
				break;
			}
		}
		if(verifi == true && (cont%8) == 0){
			verifi = true;
		}
		else{
			verifi = false;
		}
		System.out.printf("A sequência binaria de 8 bit's: " + sequen + (verifi == true ? " esta correta." : " está incorreta.") );
	}
}
