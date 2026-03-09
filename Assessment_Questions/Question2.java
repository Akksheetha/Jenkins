package Assessment_Questions;
import java.util.Scanner;
public class Question2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int input1 = sc.nextInt();
		int input2 = sc.nextInt();
		int input3 = sc.nextInt();
		int lastdigit = 0,secondlast = 0;
		if(input1%10 < input2%10) {
			lastdigit = input1%10;
		}
		else if(input2%10 < input3%10) {
			lastdigit = input2%10;
		}
		else if(input3%10<input1%10) {
			lastdigit = input3%10;
		}
		if(input1%100 < input2%100) {
			secondlast = input1%100;
		}
		else if(input2%100 < input3%100) {
			secondlast = input2%100;
		}
		else if(input3%100<input1%100) {
			secondlast = input3%100;
		}
		System.out.println(secondlast*10+lastdigit);
	}

}
