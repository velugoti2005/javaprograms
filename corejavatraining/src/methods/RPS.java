package methods;
import java.util.*;
public class RPS {
	static Scanner sc = new Scanner(System.in);
	static int cs;
	static int us;
	static int tie;
	public static void gameStart() {
		Random rd=new Random();
		String arr[]= {"r","s","p"};
		System.out.println("Enter user choice:");
		int usi=sc.nextInt();
		if(usi<0 || usi>2)
		{
			System.out.println("Invalid user input");
			System.out.println("Enter valid");
			usi=sc.nextInt();
			//return;
		}
		String usc=arr[usi];
		System.out.println("User choice:"+usc);
		int cmi=rd.nextInt(3);
		String cmc=arr[cmi];
		System.out.println("computer choice:"+cmc);
		if(usc.equals(cmc))
		{
			System.out.println("Game is tie");
			tie++;
		}
		else if(usc.equals("s")&& cmc.equals("p")||usc.equals("r")&&cmc.equals("s")||usc.equals("p")&&cmc.equals("r"))
		{
			System.out.println("User wins");
			us++;
		}
		else 
		{
			System.out.println("Computer Wins");
			cs++;
		}
	}
	public static void score()
	{
		System.out.println("Computer Score:"+cs);
		System.out.println("User Score:"+us);
		System.out.println("Tie Score:"+tie);
	}
	public static void main(String[] args) {
		
		System.out.println("1.start game \n 2.checkscore \n 3.exit");

		boolean start=true;
		while(start) {
			System.out.println("Enter choice:");
		int choice = sc.nextInt();
		switch(choice)
		{
		case 1:gameStart();
		      break;
		case 2:score();
		      break;
		case 3:
			   System.out.println("Come again and play");
			   start=false;
			   break;
	     default:
	    	 System.out.println("Invalid Choice please choose valid choice");
		}
		}
		
	}

}
