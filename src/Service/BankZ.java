package Service;

import java.util.List;
import java.util.Optional;

import Exception.InsufficientBalanceException;
import Model.AccountZ;

public class BankZ {
	private static BankZ instance;
	private List<AccountZ> accounts;

	private BankZ() {
		accounts = FileStorageZ.load();
	}

	public static BankZ getInstance() {
		if(instance==null) instance = new BankZ();
		return instance;
	}
	
	public  synchronized void addAccount(AccountZ acc) {
		accounts.add(acc);
		FileStorageZ.save(accounts);
	}
	
	public synchronized Optional<AccountZ> findById(int accNo){
		return accounts.stream().filter(a -> a.getAccountNumber()
		== accNo).findFirst();
	}
	
	public synchronized void deposit(int accNo, double amount) {
		findById(accNo).ifPresentOrElse(a -> {
            a.deposit(amount);
            FileStorageZ.save(accounts);
            System.out.println("Deposit successful!");
        }, () -> {
            System.out.println("Account not found!");
        });
    }

	 public synchronized void withdraw(int accNo, double amount) throws InsufficientBalanceException {
		 Optional<AccountZ> acc = findById(accNo);
	        if (acc.isPresent()) {
	            acc.get().withdraw(amount);
	            FileStorageZ.save(accounts);
	            System.out.println("Withdrawal successful!");
	        } else {
	            throw new InsufficientBalanceException("Account not found!");
	        }
	    }
	 public List<AccountZ> getAllAccounts() {
	        return accounts;
	    }
}