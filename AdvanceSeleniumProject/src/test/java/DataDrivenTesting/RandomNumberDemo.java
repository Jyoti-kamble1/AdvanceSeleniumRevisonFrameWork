package DataDrivenTesting;

import java.util.Random;

public class RandomNumberDemo {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Random random = new Random();
		int randomNumber = random.nextInt(100);
		System.out.println(randomNumber);
	}

}
