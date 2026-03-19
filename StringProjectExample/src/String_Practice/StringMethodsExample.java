package String_Practice;

public class StringMethodsExample {
	public static void main(String[] args) {
		String text = "Govindraj is funny guy😪😪!!!";
		int size = text.length();
		
		System.out.println("Total size -> "+ size);
		System.out.println(text.charAt(2));
		System.out.println(text.indexOf('r'));
		System.out.println(text.lastIndexOf('!'));
		
		text = text.toLowerCase();
		System.out.println( text);
		text = text.toUpperCase();
		System.out.println(text);
		
		String name = "Mani Kumar";
		System.out.println(name.substring(0));
		System.out.println(name.substring(0,5));
		
		
		String name2 = "   Yasogan   ";
		name2 = name2.trim();
		System.out.println(name2);
		
		
		//contains 
		String name1 = "Muthuyammal college";
		System.out.println(name1.contains("m"));
		
		//Split
		String name3 = "hari|jai|raj";
		String n[] =name3.split("\\|");
		System.out.println(n[1]);
		
	}

}
