package String_Practice;

import java.util.Scanner;

public class DuplicateCharacter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Value");
		String s = sc.nextLine();
		
		char[] ch = s.toCharArray();
		System.out.println("Enter the Duplicate Value");
		for(int i=0;i<ch.length;i++) {
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					System.out.println(ch[i]);
					break;
				}
			}
		}
	}

}
