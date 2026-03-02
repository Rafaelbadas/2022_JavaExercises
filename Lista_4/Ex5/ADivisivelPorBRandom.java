//Rafael Augusto Sabino da Silva
import java.lang.Math;
public class ADivisivelPorBRandom {
	public static void main (String[] args) {
		int a = (int)(Math.random() * 1000);
		int b = (int)(Math.random() * 20);
		if(a % b == 0){
			System.out.println("É divisivel " + a + " " + b);
		}
		else{
			System.out.println("Não é divisivel " + a + " " + b);
		}
	}
}

