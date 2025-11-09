package Model;

import Exception.InsufficientBalanceException;

public class CurrentAccountZ extends AccountZ {
	private static final double overDraft_Limit = -1000.00;
	
	public CurrentAccountZ(int accNo,String accHol,double bal){
		super(accNo,accHol,bal,AccountTypeZ.CURRENT);
	}
	@Override
	public void deposit(double amount) {
		balance += amount;
	}
	@Override
	public void withdraw(double amount) throws InsufficientBalanceException {
		if(balance-amount>=overDraft_Limit) {
			balance -= amount;
		}else {
			throw new InsufficientBalanceException("Balance is Insufficient gone through over over_draft_balance : "+overDraft_Limit);
		}
	}	
}

