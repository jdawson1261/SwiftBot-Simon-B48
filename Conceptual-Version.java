//Basic Concept for what the program could look like
//Bare bones but should work as a base if anyone needs it

import java.util.Random;
import java.util.ArrayList;

public class Swiftbot_Conceptual {
	
	//Declare global Variables
	static ArrayList<String> Order = new ArrayList<>(); //Stores the order
	static Random rand = new Random(); // Declares the thing used for randomness
	static int CurrentRound = 0;
	

	public static void main(String[] args) 
        {
                //Main Loop here
	}
	
	public static void PlaySequence()
	{
		for (int i = 0; i <= Order.size(); i++) 
		{
			if (Order.get(i) == "1") 
			{
				//Logic for first light
			}
			else if (Order.get(i) == "2") 
			{
				//Logic for second light
			}
			else if (Order.get(i) == "3") 
			{
				//Logic for third light
			}
			else if (Order.get(i) == "4") 
			{
				//Logic for fourth light
			}
			else 
			{
				//Should never happen, return error
			}
		}	
	}
	
	public static void AddToSequence() 
	{
		//Just add a random number between 1-4 to the sequence
		//Why I made a whole function for this I have no idea
		int value = rand.nextInt(4 - 1 + 1) + 1;
                Order.add(Integer.toString(value)); //Converts to string and adds it to the order list
	}

        public static boolean Playing() 
	{
		//If this function returns false, the player lost (wrong input or too slow)
		//If it returns true, we continue the loop
		
		//On button pressed
		//Each button gives us a number when pressed
		//Temp for clarity purposes is ButtonInputNumber
		String ButtonInputNumber = "-1"; //Temp does nothing
		for (int i = 0; i <= Order.size(); i++) 
		{
			if (ButtonInputNumber != Order.get(i)) 
			{
				return false;
			}
		}
		return true;
		
	}

	public static void EndGame(boolean lost) 
	{
		//All the code here handles the ending of  the game and the diffrent versions of it
		if (CurrentRound >= 5) 
		{
			//------------------------
			//Dance Logic
			//------------------------
		}
		System.out.println(CurrentRound);
		if (lost) 
		{
			System.out.println("Game Over!"); //Logic for if the game is lost
			return;
		}
		//Unfinished will compleate later
	}

}
