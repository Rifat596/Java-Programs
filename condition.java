import java.util.Scanner;
public class condition {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the value of A: ");
        int a = sc.nextInt();

        System.out.println("Enter the value of B: ");
        int b = sc.nextInt();

        if(a>b){
          System.out.println("A is greater than B");  
        }
        else if(b>a){
          System.out.println("B is greater than A");
        }
        else{
          System.out.println("Equal");
        }

      sc.close();

    }
    
}
