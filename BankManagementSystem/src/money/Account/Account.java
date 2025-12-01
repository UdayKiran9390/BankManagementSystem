package money.Account;

import java.io.Serializable;
import java.util.Random;

 public abstract class Account implements Serializable {
	private   long accountNo;
	private String accHolderName;
	private int accBalance;
	Random r=new Random();
	public Account() {
	}
	public Account(String accHolderName, int accBalance) {
	 this.accountNo = r.nextLong(123456789123l);
		this.accHolderName = accHolderName;
		this.accBalance = accBalance;
	}
	public String getAccHolderName() {
		return accHolderName;
	}
	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}
	public int getAccBalance() {
		return accBalance;
	}
	public void setAccBalance(int accBalance) {
		this.accBalance = accBalance;
	}
	final public long getAccountNo() {
		return accountNo;
	}
	public abstract void amountDeposit(int amount);
	public abstract void amountWithdraw(int amount);
	public abstract int availableBalance();
	public abstract int calculateIntrest();
}
