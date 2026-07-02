import java.util.Random;
import java.util.Scanner;

public class HeadsOrTails {
    public static void main(String[] args)
    {

	Scanner scanner = new Scanner(System.in);
	Random random = new Random();

	System.out.println("who are you?");
	System.out.println(">");
	String name = scanner.nextLine();

	System.out.println("Hello "+name+" !");
	    
	

        int heads = 0;
        int tails = 0;

        System.out.println("Tossing a coin");

        for (int i = 1; i <= 3; i++) {
            boolean isHeads = random.nextBoolean();

            if (isHeads)
		{
                System.out.println("Round " + i + ": Heads");
                heads++;
            } else
		{
                System.out.println("Round " + i + ": Tails");
                tails++;
            }
        }

        System.out.println("Heads: " + heads + ", Tails: " + tails);


	if(heads > tails){
	    System.out.println("you won!");
	}
	else{
	    System.out.println("you lost!");
	}
	
	    
	
    }
}
