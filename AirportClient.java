package airport;

public class AirportClient 
{

	public static void main(String[] args) 
	{
		Airport myAirport = new Airport("Laguardia", 32, 20);
		System.out.println(myAirport.getAirportCode());
		System.out.println(myAirport.getGates());
		System.out.println(myAirport.getnumApO());
	}

}
