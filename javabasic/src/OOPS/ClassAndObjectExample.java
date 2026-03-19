package OOPS;

public class ClassAndObjectExample {
	
	public static void main(String[] args)
	{
		StudentClass obj= new StudentClass();
		obj.RegNo=621723104107l;
		obj.Name="Yasogan S";
		
		System.out.println(obj.RegNo +"\n"+obj.Name);
		
		StudentClass s2 = new StudentClass();
		s2.Age=20;
		s2.Gender = "Male";
	    s2.Dept = "CSE";
	    
	    System.out.println(s2.Age+"\n" +s2.Gender);
		
	}
	

}
