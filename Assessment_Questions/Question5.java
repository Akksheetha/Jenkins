package Assessment_Questions;
import java.util.Scanner;
public class Question5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[10];
		int ans = 0;
		System.out.println("Enter the scores or negative number to stop : ");
		for(int i = 0;i<10;i++) {
			arr[i] = sc.nextInt();
			if(arr[i]<0) {
				break;
			}
		}
		System.out.println("Scores before processing");
		for(int i = 0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.println("Scores after processing");
		for(int i = 0;i<arr.length;i++) {
			
			if(arr[i]%8==0) {
				ans = 2;
			}
			else if(arr[i]%10==3) {
				ans = 3;
			}
			else if(arr[i]%9==0) {
				ans = 4;
			}
			else if(arr[i]%2==0) {
				ans = 0;
			}
			else if(arr[i]%2!=0) {
				ans = 1;
			}
			else {
				ans = arr[i];
			}
			System.out.print(ans+" ");
		}
	}

}
