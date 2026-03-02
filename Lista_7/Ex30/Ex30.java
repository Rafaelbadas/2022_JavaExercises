//Rafael Augsto Sabino da Silva
import java.util.Scanner;
public class Ex30 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("1 - Criptografar\n2 - Descriptografar\n3 - Sair");
		int menuslct = ler.nextInt();
		String frasedescrpt = "";
		String frasecript = "";
		String zenit = "zenitZENIT";
		String polar = "polarPOLAR";
		boolean verif = false;
		do{
			switch(menuslct){
				case 1:
				frasecript = "";
				ler.nextLine();
				frasedescrpt = ler.nextLine();
				frasedescrpt = frasedescrpt.trim();
				for(int i = 0; i <frasedescrpt.length(); i++) {
					char c = frasedescrpt.charAt(i);
					if       (c >= 'a' && c <= 'm') c += 13;
					else if  (c >= 'A' && c <= 'M') c += 13;
					else if  (c >= 'n' && c <= 'z') c -= 13;
					else if  (c >= 'N' && c <= 'Z') c -= 13;
					frasecript += c;
				}
				System.out.println(frasecript);
				break;
				case 2:
				frasedescrpt = frasedescrpt.trim();
				if(frasedescrpt == ""){
					System.out.println("Frase vazia, primeiro escreva algo");
					break;
				}
				frasedescrpt = "";
				for(int i = 0; i <frasecript.length(); i++) {
					char c = frasecript.charAt(i);;
					if       (c >= 'a' && c <= 'm') {c += 13;}
					else if  (c >= 'A' && c <= 'M') {c += 13;}
					else if  (c >= 'n' && c <= 'z') {c -= 13;}
					else if  (c >= 'N' && c <= 'Z') {c -= 13;}
					frasedescrpt += c;
				}
				System.out.println(frasedescrpt);
				break;
				case 3:
				break;
				default:
				System.out.println("Valor inválido, tente um valor correto.");
			}
			System.out.println("1 - Criptografar\n2 - Descriptografar\n3 - Sair");
			menuslct = ler.nextInt();
		}while(menuslct!=3);
	}
}

