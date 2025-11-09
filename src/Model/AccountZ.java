package Model;

import java.io.Serializable;

import Exception.InsufficientBalanceException;

public abstract class AccountZ implements Serializable{
	protected int accountNumber;
	protected String accountHolder;
	protected Double balance;
	protected AccountTypeZ type;
	
	public AccountZ(int accountNumber,String accountHolder,Double balance,AccountTypeZ type) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.type = type;
	}

	public abstract void deposit(double amount);
	public abstract void withdraw(double amount) throws InsufficientBalanceException;
	
	public int getAccountNumber(){return accountNumber;	}
	public String getAccountHolder(){return accountHolder;}
	public double getBalance(){return balance;}
	public AccountTypeZ getAccountType(){return type;}
	
	public String toString() {
		return String.format(" AccountNumber : %d | \n AccountHolder : %s | \n AccountType : %s | \n Balance : %.2f | \n",accountNumber,accountHolder,type,balance);
	}

	public static void main(String[] args) {
	}
}
