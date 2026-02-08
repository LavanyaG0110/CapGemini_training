package assignmnet1;
import java.util.*;
public class String1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		StringBuilder sb=new StringBuilder(str);
		if(sb.toString().equals(sb.reverse().toString())) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not palindrome");
		}
		// TODO Auto-generated method stub

	}

}
