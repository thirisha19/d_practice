import java.util.Scanner;
class Account
{
	
	// states
	
	private String userName;
	private long accountNo;
	private double balance = 1500;
	static String IFSC ="HDFC00102345";
	private long phNo ;
	private int pin;
	
	Account(String userName , long phNo , int pin)
	{
		this.userName =  userName;
		this.phNo = phNo;
		this.pin = pin;
		this.accountNo = generateAccountno();
	}
	
	// generate one random acnt no
	
	long generateAccountno()
	{
		long no = (long) (Math.random()*9000000)+1000000;
		
		return no;
	}
	
	// getter method for balance 
	
	public double getBalance()
	{
		return balance;
	}
	
	// getter mehtod for userName 
	
	public String getUserName()
	{
		return userName;
	}
	
	// getter method for accounNo
	
	public long getAccountNo()
	{
		return accountNo;
	}
	
	// getter  method for phNo
	
	public long getPhNo()
	{
		return phNo;
	}
	
	// getter method for pin
	public int getPin()
	{
		return pin;
	}

	
	// setter method for pin 
	
	 public void setPin(int pin)
	{
		this.pin = pin;
		System.out.println("\t\t\tpin has updated");
	}
	
	
		
	// behaviours 
	
	void deposit(double amount)
	{
		balance += amount;
		System.out.println("\t\t\tdeposit done successfully");
	}
	
	
	void withdrawl(double amount)
	{
		if(balance >= amount)
		{
			balance -= amount;
			System.out.println("\t\t\twithdrawl done successfully");
		}
		else
		{
			System.out.println("\t\t\tinsufficient balance");
		}
	}	
}


class HDFC 
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) 
	{
		
		int option ;
		String userName;
		long phNo;
		int pin;
		Account a1=null;
		double amount;

		
		do{
			
		System.out.println("1.Create Account \n2.Check Balance \n3.Deposit \n4.Withdrawal \n5.Change Pin \n6.display Details \n0.Exit");
		System.out.print("enter any one option : ");
		option = sc.nextInt();
		switch(option)
		{
			case 1 : System.out.print("\t\tenter your name : ");
			         userName = sc.next();
			         System.out.print("\t\tenter your phone number : ");
			         phNo = sc.nextLong();
			         System.out.print("\t\tenter your pin : ");
			         pin = sc.nextInt();
					 a1 = new Account(userName,phNo,pin);
					 break;
			
			case 2 : System.out.println("\t\tyour balance:"+a1.getBalance()+" Rs");
			         break;
					 
			case 3 : System.out.print("\t\tenter deposit amount : ");
			          amount = sc.nextDouble();
					  a1.deposit(amount);
					  break;
			
			case 4 : System.out.print("\t\tenter withdrawl amount : ");
			         amount = sc.nextDouble();
					 a1.withdrawl(amount);
					 break;
			
			case 5 : System.out.print("\t\tenter your new pin");
			         pin = sc.nextInt();
					 a1.setPin(pin);
					 System.out.println("\t\tyour updated pin is : "+a1.getPin());
					 break;
			
			case 6 : System.out.println("user details");
				    System.out.println( a1.getUserName());
			         System.out.println(a1.getPhNo());
					 System.out.println(a1.getAccountNo());
					 break;
					 
			case 0 : System.out.println("\t\t\tthank you ");
			         break;
			
			
		}
		}while(option != 0);
		
	
	}
}
