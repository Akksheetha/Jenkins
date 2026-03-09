package Assessment_Questions;
import java.util.Scanner;
public class Question4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter starting number : ");
		int start = sc.nextInt();
		System.out.println("Enter Ending number : ");
		int end = sc.nextInt();
		int count = 0;
		for(int i = start;i<=end;i++) {
			if(count%10==0) {
				System.out.print("dong"+" ");
				count++;
				continue;
			}
			else if(count%5==0) {
				System.out.print("ding"+" ");
				count++;
				continue;
			}
			else {
			System.out.print(i+" ");
			count++;
			}
		}
	}

}
