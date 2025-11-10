import java.util.Scanner;
public class Main {

   public static void main(String []args) {
      Scanner input = new Scanner(System.in);
      int num2 = (int)(Math.random()*2+1);
      if (num2 == 2){
         System.out.println("lucky");
      }
      System.out.println("Welcome to magic 8 ball! Ask me a question");
      String question = input.nextLine();
      //generate random int
      int num = (int)(Math.random()*10+1);
      
      if (num==1){
         System.out.println("That is a terrible question");
      }
      else if (num==2){
         System.out.println("you suck");
      }
      else if (num==3){
         System.out.println("noooooooooooooo!");
      }
      else if (num==4){
         System.out.println("defintily not");
      }
      else if (num==5){
         System.out.println("maybe not");
      }
      else if (num==6){
         System.out.println("ugh!!!!!!!!!!!!!!!!!");
      }
      else if (num==7){
         System.out.println("you're anoying");
      }
      else if (num==8){
         System.out.println("shut up!");
      }
      else if (num==9){
         System.out.println("fogetaboutit");
      }
      else if (num==10){
         System.out.println("sdjfhfhweiuhkdsfijj");
      }
   }
}
