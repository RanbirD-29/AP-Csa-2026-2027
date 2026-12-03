package Recursion;
import java.util.Scanner;
public class NumberGuesser {
    int high;
    int low;
    Scanner s = new Scanner(System.in);
    int guesses;
    public static void main(String[] args) {
          }

    // asks for the range and starts the guessing
    public int guess() {
        System.out.println("What is your low?");
        low = s.nextInt();
        System.out.println("What is your high?");
        high = s.nextInt();
        guesses = play(low, high, s);
        System.out.println("Guesses: " + guesses);
        return guesses;
    }
    public int play(int low, int high){
        int mid = (low + high) / 2;
        
    }

}