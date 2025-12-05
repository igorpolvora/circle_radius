import java.util.Locale;
import java.util.Scanner;

public class Circle {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double radius = sc.nextDouble();
		double area = Math.PI * Math.pow(radius, 2);
		
		System.out.printf("The area value is %.4f%n ", area);
		
		sc.close();
	}

}
