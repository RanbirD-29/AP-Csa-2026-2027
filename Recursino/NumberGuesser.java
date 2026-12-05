import java.util.Scanner;

public class NumberGuesser
{
        public static void main(String[] args)
    {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter the low number: ");
    int low = input.nextInt();

    System.out.print("Enter the high number: ");
    int high = input.nextInt();

    System.out.println("Think of a number between " + low + " and " + high + ".");

    int guesses = playInteractive(low, high, input);

    System.out.println("Total guesses: " + guesses);
    }

    private static int count = 0;
   
    public static int playInteractive(int low, int high, Scanner input)
    {
        if(low > high){
            System.out.println("Error, Did you change your number?");
            return 0;
        }
        count ++;
    int mid = (low + high) / 2;
    
    System.out.println("is your number " + mid);
    System.out.println("H(higher)? " + "L(lower)? " +"C(correct)?");
    String answer = input.next();
    if(answer.equals("H")){
        low = mid + 1;
        playInteractive(low, high, input);

    }else if(answer.equals("L")){
        high = mid - 1;
        playInteractive(low, high, input);

    }else if (answer.equals("C")){
        System.out.println("I guessed it you suck!");
        
    }return count;
    }
}