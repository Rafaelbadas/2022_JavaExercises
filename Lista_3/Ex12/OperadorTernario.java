//Rafael Augusto Sabino da Silva
import java.lang.Math;
public class OperadorTernario {
	public static void main (String[] args) {
		int a = (int)(Math.random() * 100);
		int b = (int)(Math.random() * 100);
		System.out.println(a < b ? "a < b": "a >= b");
	}
}

