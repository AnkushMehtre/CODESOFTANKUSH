import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;
class NumberGuesse 
{
  public void numberGuesseingGame() throws IOException
  {
    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    
    
     int exit=0;
    do
    {
       System.out.println("Note: \n you have only 10 chance to guesse the number");
       int i=1;
       Random r=new Random();
       int randomInt=r.nextInt(1,100+1);
      int limit=10;
      int score=10;
       
       while (i<=limit) 
       {
          int userIn=0;
          System.out.print("guess the number = ");
         userIn=Integer.parseInt(br.readLine());
         
         
          if(randomInt<userIn)
          {
            System.out.println("the number is to high");
          }
          else if(randomInt>userIn)
          {
            System.out.println("the number is to low ");

          }
          else
          {
            System.out.println("congratulation you guessed the number "+ randomInt);
            break;
          }
          i++;
          score--;//to calculate the score
       }
       System.out.println("your score = "+score*10);
       System.out.println("you want to paly again the game enter 0 else 1");
       exit=Integer.parseInt(br.readLine());


    }while(exit!=1);
  }
    
}

public class RandomNumber 
{
    public static void main(String[] args) throws IOException
    {
        NumberGuesse n=new NumberGuesse();
        n.numberGuesseingGame();
    }
}
