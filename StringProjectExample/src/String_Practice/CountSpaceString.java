package String_Practice;

import java.util.Scanner;

public class CountSpaceString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Type your words ??");
		String s = sc.nextLine();
		s = s.trim();
		int count =1;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==' '&&s.charAt(i+1)!=' ')
				count++;
		}
		System.out.println(count);
		
	}

}
