package Service;

import Model.AccountTypeZ;
import Model.AccountZ;
import Model.CurrentAccountZ;
import Model.SavingsAccountZ;

public class AccountFactoryZ {
	public static AccountZ createAccount(AccountTypeZ type,int accNo,String accHol,double initialBalance) {
		return switch(type) {
		case SAVINGS->new SavingsAccountZ(accNo,accHol,initialBalance);
		case CURRENT->new CurrentAccountZ(accNo,accHol,initialBalance);
		};
	}
}