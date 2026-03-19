package BasicProgram;
import java.util.Scanner;
class Leat{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        
       if(a<0 || b<0){
        System.out.println("Invalid input");
       }
        else{
            int max = (a>b)?a:b;
            while(max%a!=0 || max%b!=0){
                max++;
            }
            System.out.println(max);


        }
    }
}