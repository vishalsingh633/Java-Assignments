import java.util.Scanner;
import java.util.Random;


public class Decodelabs_Java_P1{
static Scanner sc=new Scanner(System.in);


static void game(){
        Random random = new Random();
       
        int num = random.nextInt(100) + 1;
        int guesses = 0;
   
    while(true){
        
        System.out.print("enter number betweeen 1 to 100 :");
        int num1=sc.nextInt();
        guesses++;
        
        if(num==num1){
        System.out.println("you won ");
        System.out.println("Total guesses: " + guesses);
         break;
        }
        else if(num>num1){
          System.out.println("to low");  
        }

        else{
            System.out.println("to high");
        }
     }
   }
 

    public static void main (String[] args){
      
      System.out.println("let's play game ");
      game();


while(true){
      System.out.print("Do you want to play again \u001B[32m[Y/N]: \u001B[0m");
        String ans= sc.next();
         if(ans.equalsIgnoreCase("y")){
          System.out.println("let's play again");  
          game();
         
        }
        else if(ans.equalsIgnoreCase("n")){
             System.out.println("Exiting......");
            System.exit(0);
            break;
        }
        else{
          System.out.println("invalid input ");
        }
      }
       
        
     
      
    }
}  

