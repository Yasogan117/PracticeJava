package String_Practice;

import java.util.Arrays;
import java.util.Scanner;

public class AnagaramsString {
 public static void main(String [] args) {
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter the value1");
	 String s1 = sc.nextLine();
	 System.out.println("Enter the value2");
	 String s2 = sc.nextLine();
	 
//	 s1 = s1.toLowerCase();
//	 s2 = s2.toLowerCase();
//	 
//	 char[] a = s1.toCharArray();
//	 char[] b = s2.toCharArray();
//	 
//	 Arrays.sort(a);
//	 Arrays.sort(b);
	  
//	 if(Arrays.equals(a,b)) {
//		 System.out.println("Anagrams");
//	 }	 
//	 else {
//		 System.out.println("Not Anagrams");
//	 }
	 int count[] = new int[26];
	 for(int i=0;i<s1.length();i++) {
		 count[s1.charAt(i)-'a']++;
		 count [s1.charAt(i)-'a']--;
	 }
	 boolean flag = false;
	 for(int i=0;i<26;i++) {
		 if(count[i]!=0) {
			 flag = true;
			 break;
		 }
	 }
	 if(!flag) {
		 System.out.println("Anagrams");
	 }
	 else {
		 System.out.println("Not Anagrams");
	 }
 }
}
