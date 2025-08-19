import java.util.*;
class randomnumber{
    Random random=new Random();
     private int n = random.nextInt(0,101);
     int score=0;

   public int takeuserinput(){
       Scanner sc=new Scanner(System.in);
       System.out.println("Guess a number");
       int number=sc.nextInt();
        return number;
    }
    int isCorrectNumber(int number){
        if(n==number){
            System.out.println("Correct");
            System.out.println("Your Score = "+score);
            return 1;
        } else if (n>number) {
            System.out.println("Guess Higher");
            score++;
            return 0;
        }
        else
            System.out.println("Guess Lower");
        score ++;
        return 0;
    }
}
public class practiceset2 {
    public static void main(String[] args) {
        randomnumber r = new randomnumber();
        int x=0;
        while (x == 0) {
            int number = r.takeuserinput();
            x = r.isCorrectNumber(number);
        }
    }
}
