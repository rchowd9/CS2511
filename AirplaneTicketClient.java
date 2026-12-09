package airplaneticket;

public class AirplaneTicketClient 
{

	public static void main(String[] args) 
	{
		AirplaneTicket flyer = new AirplaneTicket(300, 4, "A", true, 230.50);
		AirplaneTicket Jamie = new AirplaneTicket(300, 4, "A", true, 230.50);
		System.out.println(flyer);
		System.out.println(flyer.equals(Jamie));
		System.out.println(flyer.getFlightNumber());
		System.out.println(flyer.getSeatNumber());
		System.out.println(flyer.getSeatLetter());
		System.out.println(flyer.getIsExtraLegroomTicket());
		System.out.println(flyer.getTicketPrice());
		flyer.setFlightNumber(23);
		flyer.setSeatNumber(1);
		flyer.setSeatLetter("B");
		flyer.setTicketPrice(450);
		System.out.println(flyer);
		UpgradedTicket Ashok = new UpgradedTicket(350, 3, "B", true, 475.20, 50);
		System.out.println(Ashok);
		System.out.println(Ashok.getUpgradeFee());
		System.out.println(Ashok.getTicketPrice());
		Ashok.setUpgradeFee(40);
		System.out.println(Ashok);
		
	}

}
