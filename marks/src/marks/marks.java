package marks;
import java.util.Scanner;

public class marks {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int sub1 = scan.nextInt();
		int sub2 = scan.nextInt();
		int sub3 = scan.nextInt();
		int sub4 = scan.nextInt();
		int sub5 = scan.nextInt();
		int total = sub1+sub2+sub3+sub4+sub5;
		double average = total / 5.0; 
		System.out.println("total mark:"+average);
		scan.close();
	}
	
}
