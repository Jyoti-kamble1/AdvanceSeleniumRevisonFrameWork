package DataDrivenTesting;

public class AlphanumricRandomNum {

	public static void main(String[] args) 
	{
		String alphanum="ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
		StringBuilder sb=new StringBuilder(5);
		for(int i =1;i<=10;i++)
		{
			int random=(int)(alphanum.length()*Math.random());
			sb.append(alphanum.charAt(random));
		}
		System.out.println(sb);
		

	}

}
