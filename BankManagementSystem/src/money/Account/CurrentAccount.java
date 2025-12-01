package money.Account;

import java.util.Random;

public class CurrentAccount extends Account {
	public CurrentAccount() {}
	public CurrentAccount(String accountHolderName, int accountBalance) {
		super(accountHolderName,accountBalance);
	}
	@Override
	public void amountDeposit(int amount) {
		if(amount>0) {
		int balance=getAccBalance();
		balance=balance+amount;
		setAccBalance(balance);
		System.out.println("rupees"+amount+" diposited succesfully");
		}
		else {
			throw new InvalidAmountException();
		}
		
	}
	@Override
	public void amountWithdraw(int amount) {
		if(getAccBalance()>=amount) {
			int balance=getAccBalance();
			balance=balance-amount;
			setAccBalance(balance);
			System.out.println("rupees"+amount+" withdrawn succesfully");
			}
		else {	
			throw new InSufficientBalanceException();
		}			
	}
	@Override
	public int availableBalance() {
		return getAccBalance();
	}
	@Override
	public int calculateIntrest() {
		return availableBalance()*4;
	}
	public void CurrentAccountDetails() {
		System.out.println("AccountNo:"+getAccountNo());
		System.out.println("AccountHolderName:"+getAccHolderName());
		System.out.println("AccountBAlance:"+getAccBalance());
		System.out.println("intrest:"+calculateIntrest());
	}
	public CurrentAccount getAccountDetails() {
		return new CurrentAccount();
	}

}
