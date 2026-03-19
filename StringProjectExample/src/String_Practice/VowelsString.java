package String_Practice;

import java.util.Scanner;

public class VowelsString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the type");
		String s = sc.nextLine();
		
		s = s.toLowerCase();
		
		int vowel =0 , con =0,digit =0,count=0;
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				vowel++;
			else if(ch>='a'&&ch<='z')
				con++;
			else if(ch>='0'&& ch<='9')
				digit++;
			else if(ch==' '&&ch!=' ')
				count++;

		}
		System.out.println(vowel +" "+con +" "+digit+" "+count);
		
		
		
	}

}
