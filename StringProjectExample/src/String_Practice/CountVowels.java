package String_Practice;

import java.util.Scanner;

public class CountVowels {
	    public static void main (String[] args){
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the value");
	        String s = sc.nextLine();
	        int vowels = 0;
	        int consonants = 0;
	        int digits =0;
	      for(int i=0;i<s.length();i++){
	        char ch = s.charAt(i);
	        if(Character.isLetter(ch)){
	            ch = Character.toLowerCase(ch);
	            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
	            vowels++;
	            else
	            consonants++;
	      }
	      else if(Character.isDigit(ch)){
	        digits++;
	      }
	      else if(ch==' '){
	        continue;
	      }
	      else{
	        System.out.println("Invalid input");
	        return;
	      }
	    }
	    System.out.println(vowels);
	    System.out.println(consonants);
	    System.out.println(digits);
	}
	}


