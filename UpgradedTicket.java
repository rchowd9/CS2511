package airplaneticket;

public class UpgradedTicket extends AirplaneTicket
{
	private int upgradeFee;
	private int seatNumber;
	private double ticketPrice;
	private boolean isExtraLegroomTicket;
	
	public UpgradedTicket(int fN, int sN, String seatLetter, boolean ELT, double tP, int uF)
	{
		super(fN, sN, seatLetter, ELT, tP);
		upgradeFee = uF;
	}
	
	public int getUpgradeFee()
	{
		return upgradeFee;
	}
	
	public void setUpgradeFee(int upgradeFee)
	{
		if (upgradeFee >= 40 && upgradeFee <= 100)
		{
			this.upgradeFee = upgradeFee;
		}
	}
	
	public void setSeatNumber(int newSeatN)
	{
		if (seatNumber >= 1 && seatNumber <= 5)
		{
			this.seatNumber = newSeatN;
		}
	}
	
	public double getTicketPrice()
	{
		return this.ticketPrice += upgradeFee;
	}
	
	public void setIsExtraLegroomTicket(boolean extraLegT)
	{
		this.isExtraLegroomTicket = extraLegT;
		extraLegT = true;
	}
	
	public String toString()
	{
		return "Upgraded Ticket" + "\n" + super.toString() + " " + "Plus upgrade fee of" + " " + upgradeFee + " " + "dollars" + " " + "=" + " " + "Total price of" + " " + getTicketPrice();
	}
}
