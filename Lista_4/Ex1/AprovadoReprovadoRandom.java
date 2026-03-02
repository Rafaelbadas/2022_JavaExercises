//Rafael Augusto Sabino da Silva
import java.lang.Math;
public class AprovadoReprovadoRandom {
	public static void main (String[] args) {
		int nota = (int)(Math.random() * 10);
		if(nota < 6){
			System.out.println("Nota: " + nota + "\nReprovado!");
		}
		else{
			System.out.println("Nota: " + nota + "\nAprovado!");
		}
	}
}

