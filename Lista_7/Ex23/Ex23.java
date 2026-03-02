//Rafael Augsto Sabino da Silva
import java.util.Scanner;
public class Ex23 {
	public static void main (String[] args) {
		StringBuilder sb=new StringBuilder();
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite seu nome completo: ");
		String nomec = ler.nextLine();
		nomec = nomec.trim();
		String ultnome = "";
		int tamanho = 0;
		for(int i = nomec.length()-1; i>=0;i--){
			if(nomec.charAt(i) == ' '){
				break;
			}
			ultnome += nomec.charAt(i);
		}
		sb.append(ultnome);
		sb.reverse();
		System.out.println(sb);
	}
}

