package JavaPrograming;

public class LoopStatementExample {
public static void main(String[] args) {
	//loop
	//for loop
	
//	for(int i=5;i>0;i--) {  //initalization ;validation ; update;
//		System.out.println(i);
//	}
	//enhanced for loop
	String[] name = {"yaso","yoga","gowtham","govi"};
    
//	for(int i=0;i<name.length;i++) {
//		System.out.println(name[i]);
//	}

	for(String names : name) {
		System.out.println(names);
	}


}

}
