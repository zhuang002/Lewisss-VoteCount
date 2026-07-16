import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		String s=sc.nextLine();
		s=sc.nextLine();
		
		int acount=0;
		int bcount=0;
		
		/*
		 * for (init;cond;update) {
		 * }
		 * 
		 * i++ means i=i+1 means i+=1; increase i by 1
		 * 
		 * i+=5 means i=i+5; increase i by 5
		 */
		for (int i=0;i<n;i++) {
			char c = s.charAt(i);
			if (c=='A') {
				acount++;
			} else {
				bcount++; //bcount+=1; bcount=bcount+1; 
			}
		}
		if (acount>bcount) {
			System.out.println("A");
		} else if (acount<bcount) {
			System.out.println("B");
		} else {
			System.out.println("Tie");
		}
	}

}
