import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.*;

class Calculate
{
    double percentage,avrage;
    double sum=0;
    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    public void gardeCalculator() throws Exception
    {
        double subject[]=new double[5];
        for(int i=0;i<subject.length;i++)
        {
            int j=1;
            System.out.print("enter the marks of "+ j +" subject = ");
           double temp=Double.parseDouble(br.readLine()); // to avoid greater than 100nmarks in each subject
           if(temp>=0&&temp<=100)
           {
            
            subject[i]=temp;  
            sum+=subject[i]; 
            j++;
           }
           else
           {
               System.out.println("enter marks between 0 to 100");
               i--; 
           }
             
        }
        avrage=sum/subject.length;
        percentage=(sum/500)*100;

        if(percentage>=95&&percentage<=100)
        {
            System.out.println("your garde is : A+");
            System.out.println("your avrage marks is : "+avrage);
            System.out.println("your sum of total marks is : "+sum+"out of 500");
        }
        else if(percentage>=85&&percentage<95)
        {
           System.out.println("your garde is : A");
           System.out.println("your avrage marks is : "+ avrage);
           System.out.println("your sum of total marks is : "+sum+" out of 500");
        }
        else if(percentage>=75&&percentage<85)
        {
            System.out.println("your garde is :B+");
            System.out.println("your avrage marks is : "+ avrage);
            System.out.println("your sum of total marks is : "+sum+" out of 500");
        }
        else if(percentage>=40&&percentage<75)
        {
            System.out.println("your garde is : B");
            System.out.println("your avrage marks is : "+avrage);
            System.out.println("your sum of total marks is : "+sum+" out of 500");
        }
        else
        {
            System.out.println("you are fail");
            System.out.println("your avrage marks is : "+avrage);
            System.out.println("your sum of total marks is : "+sum+" out of 500");
        }
        
    }
}

public class StudentGradeCalculator
{
    public static void main(String[] args) throws Exception
    {
        Calculate c=new Calculate();
        c.gardeCalculator();
    }
}