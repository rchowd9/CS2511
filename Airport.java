package airport;

public class Airport 
{
		public static int numOfAirportObjectsCreated = 0;
		static int numOfRunways = 32;
		private String airportCode;
		private int gates;
		
		public static int getnumApO()
		{
			return numOfAirportObjectsCreated;
		}
		
		public Airport()
		{
			airportCode = "JFK";
			gates = 0;
			numOfRunways = 0;
			numOfAirportObjectsCreated++;
		}
		
		void setnumRunways(int newRunways)
		{
			numOfRunways = newRunways;
		}
		
		public Airport(String airportCode_i, int gates_i, int numRunw)
		{
			if(airportCode_i.length() != 0)
			{
				airportCode = airportCode_i;
			}
			else
			{
				airportCode = "JFK";
			}
			
			if (gates_i > 0)
			{
				gates = gates_i;
			}
			else
			{
				gates = 0;
			}
			numOfAirportObjectsCreated++;
			numOfRunways = numRunw;
		}
		
		public String getAirportCode()
		{
			return airportCode;
		}
		
		public void setGates(int gates_s)
		{
			if (gates_s > 0)
			{
				gates = gates_s;
			}
			else
			{
				System.out.println("Invalid set gate");
			}
		}
		
		public int getGates()
		{
			return gates;
		}
		
		

		public int getnumOfRunways() 
		{
			// TODO Auto-generated method stub
			return 0;
		}
		
		
}
