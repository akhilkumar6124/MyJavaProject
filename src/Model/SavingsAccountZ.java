package Model;

import Exception.InsufficientBalanceException;

public class SavingsAccountZ extends AccountZ{
	private static final Double min_Balance = 500.00;
	
	public SavingsAccountZ(int accNo,String accHol,double bal) {
		super(accNo,accHol,bal,AccountTypeZ.SAVINGS);
	}
	@Override
	public void deposit(double amount) {
		balance += amount;
	}
	@Override
	public void withdraw(double amount) throws InsufficientBalanceException{
		if(balance-amount>=min_Balance) {
			balance -= amount;
		}else {
			throw new InsufficientBalanceException("Balance is Insufficient gone through over min_balance : "+min_Balance); 
		}
	}
}

