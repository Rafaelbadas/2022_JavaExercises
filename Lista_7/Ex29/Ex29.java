//Rafael Augsto Sabino da Silva
import java.util.Scanner;
public class Ex29 {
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
				for(int i=0;i<frasedescrpt.length();i++){
					for(int j=0;j<zenit.length();j++){
						if(frasedescrpt.charAt(i) == zenit.charAt(j)){
							frasecript += polar.charAt(j);
							verif = true;
						}
					}
					if(!verif){
						frasecript += frasedescrpt.charAt(i);
					}
					verif = false;
				}
				System.out.println(frasecript);
				break;
				case 2:
				frasedescrpt = frasedescrpt.trim();
				if(frasedescrpt == ""){
					System.out.println("Frase vazia, primeiro escreva algo");
					break;
				}
				for(int i=0;i<frasecript.length();i++){
					for(int j=0;j<polar.length();j++){
						if(frasecript.charAt(i) == polar.charAt(j) && frasedescrpt.charAt(i) == zenit.charAt(j)){
							frasecript = frasecript.replace(frasecript.charAt(i),zenit.charAt(j));
							verif = true;
						}
					}
					if(!verif){
						continue;
					}
					verif = false;
				}
				System.out.println(frasecript);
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

