package bankaccount;

public class BankAccount 
{
	private String name;
	private double balance;
	private boolean isAccountFrozen;
	private String bankAccountNumber;
	
	public BankAccount(String n, double b, boolean isAccFroz, String banAccNum)
	{
		name = n;
		balance = b;
		isAccountFrozen = isAccFroz;
		bankAccountNumber = banAccNum;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setName(String newName)
	{
		if (newName.length() >= 1)
		{
			name = newName;
			return;
		}
	}
	
	public double getBalance()
	{
		return balance;
	}
	
	public void setBalance(double bal)
	{
		balance = bal;
	}
	
	public boolean getAccFrozenStatus()
	{
		return isAccountFrozen;
	}
	
	public void setAccountFrozen(boolean accFrozen)
	{
		isAccountFrozen = accFrozen;
	}
	
	public String getbankAccountNumber()
	{
		return bankAccountNumber;
	}
	
	public void setBankAccountNumber(String bankAccNumb)
	{
		bankAccountNumber = bankAccNumb;
	}
	
	public String toString()
	{
		return ("name" + " " + name + "balance" + balance + "accountFrozen" + isAccountFrozen + "bankAccnumb" + bankAccountNumber);
	}
	
}
