import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

import swiftbot.*;

public class SwiftBotRunningCode {

	static SwiftBotAPI swiftBot;
	static ArrayList<String> Order = new ArrayList<>(); //Stores the order
	static Random rand = new Random(); // Declares the thing used for randomness
	static int CurrentRound = 0;
	
	static final String RESET = "\u001B[0m";
	static final String CYAN = "\u001B[36m";
	static final String YELLOW = "\u001B[33m";
	static final String GREEN = "\u001B[32m";
	static final String WHITE = "\u001B[37m";
	static final String BOLD = "\u001B[1m";
	
	public static void main(String[] args)  throws InterruptedException
	{
		try 
		{
			swiftBot = SwiftBotAPI.INSTANCE;
		} catch (Exception e) {
			/*
			 * Outputs a warning if I2C is disabled. 
			 * This only needs to be turned on once by our staff.
			 * Let us know if this problem occurs!
			 */
			System.out.println("\nI2C disabled!");
			System.exit(5);
		}
		
		Scanner reader = new Scanner(System.in); // Reading from System.in
		boolean AOn = false;
		
		while (true) 
		{
			System.out.println("File Readng: 1 for wheel 0 for exit");
			
			String ans = reader.next();
			
			switch (ans) 
			{

			// Testing Camera
			case "1":
				System.out.println("Move it");
				swiftBot.move(100,100,1000);
				break;

				// Testing Button light
				
			case "2":
				System.out.println("Lights toggle");
				if (!AOn) 
				{
					swiftBot.setButtonLight(Button.A, true);
					AOn = true;
				}
				else 
				{
					swiftBot.setButtonLight(Button.A, false);
					AOn = false;
				}				
				break;
				
			case "3":
				for (int i = 0; i < 5; i++) 
				{
					AddToSequence();
				}

				PlaySequence();
				break;
				
			case "0":
				reader.close();
				System.exit(0);
				break;
			}
		}
	}
	
	public static void PlaySequence() throws InterruptedException
	{
		int[] red = new int[] { 255, 0, 0 };
		int[] blue = new int[] { 0, 0, 255 };
		int[] green = new int[] { 0, 255, 0 };
		int[] yellow = new int[] { 255 , 255 , 0};
		
		for (int i = 0; i < Order.size(); i++) 
		{
			if (Order.get(i) == "A") 
			{
				swiftBot.setUnderlight(Underlight.FRONT_LEFT, red);
				Thread.sleep(1000);
				swiftBot.disableUnderlight(Underlight.FRONT_LEFT);
			}
			else if (Order.get(i) == "B") 
			{
				swiftBot.setUnderlight(Underlight.BACK_LEFT, blue);
				Thread.sleep(1000);
				swiftBot.disableUnderlight(Underlight.BACK_LEFT);
			}
			else if (Order.get(i) == "X") 
			{
				swiftBot.setUnderlight(Underlight.FRONT_RIGHT, green);
				Thread.sleep(1000);
				swiftBot.disableUnderlight(Underlight.FRONT_RIGHT);
			}
			else if (Order.get(i) == "Y") 
			{
				swiftBot.setUnderlight(Underlight.BACK_RIGHT, yellow);
				Thread.sleep(1000);
				swiftBot.disableUnderlight(Underlight.BACK_RIGHT);
			}
			else 
			{
				//Should never happen, return error
				System.out.println("What the fuck");
			}
		}	
	}
	
	public static void AddToSequence() 
	{
		int value = rand.nextInt(4 - 1 + 1) + 1;
		if (value == 1) {
			Order.add("A"); //Converts to string and adds it to the order list
		}
		else if (value == 2) 
		{
			Order.add("B");
		}
		else if (value == 3) 
		{
			Order.add("X");
		}
		else if (value == 4) 
		{
			Order.add("Y");
		}
        
	}
	//Add 1
	//Play sequence
	//Let player play
}
