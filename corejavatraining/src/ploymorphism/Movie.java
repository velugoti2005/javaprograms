package ploymorphism;

public class Movie {
	public static void main(String[] args) {
	
	MovieTicket mi=new MovieTicket();
	mi.bookTicket(10);
	mi.bookTicket(5, false);
	mi.bookTicket(100,true,10);
	}

}
