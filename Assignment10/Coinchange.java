//Logan Kahn 2/15/2022
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Coinchange {

	public static int greedycoinchange(int initval, int[] initcoin)
	{
		
		int size=initcoin.length;
        int ans=0;
        for (int i = 0; i <size; i++) 
        { 
            while (initval >= initcoin[i])  
            { 
                initval -= initcoin[i]; 
                ans+=1;
            } 
        } 
        return ans;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 0; // n cents
		
		Scanner reader = new Scanner(System.in);  
		
		System.out.println("Please enter the value you want to make change: ");
		
		n = reader.nextInt();
		
		int[] coins = {10, 5, 1};
		// Add various denominations to test the program
		
		System.out.println("used "+ greedycoinchange(n, coins)+" coins for "+ n + " cents");
		
		
		
	}

}
