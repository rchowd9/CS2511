package bankaccount;

public class BankAccountClient 
{

	public static void main(String[] args) 
	{
		BankAccount first = new BankAccount("Gojo", 4000.0, true, "7755353");
		System.out.println(first.getName());
		System.out.println(first.getBalance());
		System.out.println(first.getAccFrozenStatus());
		System.out.println(first.getbankAccountNumber());
		System.out.println(first.toString());

	}

}
