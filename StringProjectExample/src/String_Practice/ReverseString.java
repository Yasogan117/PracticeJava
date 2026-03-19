package String_Practice;

public class ReverseString {
	public static void main(String[] args) {
String s = "hello world";


String arr[] = s.split(" ");

for(int i=0;i<arr.length;i++) {
	String w = arr[i];
	for(int j=w.length()-1;j>=0;j--) {
		System.out.print(w.charAt(j));
	}
	System.out.print(" ");
}
	}
}