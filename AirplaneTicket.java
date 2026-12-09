package airplaneticket;

public class AirplaneTicket 
{
	private int flightNumber;
	private int seatNumber;
	private String seatLetter;
	private boolean isExtraLegroomTicket;
	private double ticketPrice;
	
	public AirplaneTicket(int fN, int sN, String seatLetter, boolean ELT, double tP)
	{
		flightNumber = fN;
		seatNumber = sN;
		this.seatLetter = seatLetter;
		isExtraLegroomTicket = ELT;
		ticketPrice = tP;
	}
	
	public int getFlightNumber()
	{
		return flightNumber;
	}
	
	public void setFlightNumber(int newFn)
	{
		if (flightNumber >= 100 && flightNumber <= 999)
		{
			flightNumber = newFn;
		}
	}
	
	public int getSeatNumber()
	{
		return seatNumber;
	}
	
	public void setSeatNumber(int newSn)
	{
		if (seatNumber >= 1 && seatNumber <= 30)
		{
			seatNumber = newSn;
		}
	}
	
	public String getSeatLetter()
	{
		return seatLetter;
	}
	
	public void setSeatLetter(String seatLetter)
	{
		if (seatLetter == "A" || seatLetter == "B")
		{
			this.seatLetter = seatLetter;
		}
	}
	
	public boolean getIsExtraLegroomTicket()
	{
		return isExtraLegroomTicket;
	}
	
	public void setIsExtraLegroomTicket(boolean isELT)
	{
		if (isExtraLegroomTicket = true)
		{
			isExtraLegroomTicket = isELT;
		}
	}
	
	public double getTicketPrice()
	{
		return ticketPrice;
	}
	
	public void setTicketPrice (double ticketP)
	{
		if (ticketPrice >= 0) 
		{
			ticketPrice = ticketP;
		}
	}
	
	public String toString()
	{
		return "Flight number is" + " " + flightNumber + "\n" + "Seat is:" + " " + seatNumber + seatLetter + "\n" + "This is an extra legroom seat" + "\n" + "The price of the ticket is $" + ticketPrice;
	}
	
	public boolean equals(Object obj)
	{
		if (obj instanceof AirplaneTicket && obj != null)
		{
			AirplaneTicket temp = (AirplaneTicket) obj;
			if (temp.getFlightNumber() == flightNumber && temp.getSeatNumber() == seatNumber && this.seatLetter.equals(temp.getSeatLetter()))
			{
				return true;
			}
		}
		return false;
	}
}
