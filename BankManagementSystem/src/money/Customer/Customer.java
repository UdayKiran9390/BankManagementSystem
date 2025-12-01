package money.Customer;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import money.Account.Account;
import money.Account.CurrentAccount;
import money.Account.SavingsAccount;
public class Customer implements Serializable {
private String cName;
private int CID;
private Account a;
Random r=new Random();
public Customer() {}
public Customer(String cName,int CID) {
	this.cName = cName;
	this.CID = CID;
	this.a = a;
}
public String getcName() {
	return cName;
}
public void setcName(String cName) {
	this.cName = cName;
}
public long getCID() {
	return CID;
}
ArrayList<SavingsAccount> sa= new ArrayList<SavingsAccount>();
ArrayList<CurrentAccount> ca=new ArrayList<CurrentAccount>();
Scanner sc=new Scanner(System.in);
public void createAccount() {
	boolean start=true;
	System.out.println("WElCOME "+getcName()+"\n lets start creating account");
	while(start) {
	System.out.println("choose the account \n 1.Savings account\n 2.Current account\n 3.exist");
	int ch=sc.nextInt();
	switch(ch){
		case 1:{
			System.out.println("enter the account holder name");
			String name=sc.next();
			System.out.println("enter the intial ammount");
			int ammount=sc.nextInt();
			SavingsAccount sac= new SavingsAccount(name, ammount);
			sa.add(sac);
			System.out.println("Hey : " + sac.getAccHolderName()
					+ "Your SavingsAccount is Created Successfully With AccountNO:|| " + sac.getAccountNo());
			
		} 
		break;
		case 2:{
			System.out.println("enter the account holder name");
			String name=sc.next();
			System.out.println("enter the intial ammount");
			int ammount=sc.nextInt();
			CurrentAccount cac= new CurrentAccount(name, ammount);
			ca.add(cac);
			System.out.println("Hey : " + cac.getAccHolderName()
					+ "Your CurrentAccount is Created Successfully With AccountNO:|| " + cac.getAccountNo());
		}
		break;
		case 3:{
			System.out.println("Thank you");
			start=false;
		}
		break;
		default:System.out.println("enter the valid choice");
	}
	
}
}
public void depositTOAccount(int cid, long accountNo, int amount) {
	if (this.CID != cid) {
		throw new CustomerIDMismatchException();
	}

	for (CurrentAccount cac : ca) {
		if (cac.getAccountNo() == accountNo) {
			cac.amountDeposit(amount);
			return;
		}
	}

	for (SavingsAccount sac : sa) {
		if (sac.getAccountNo() == accountNo) {
			sac.amountDeposit(amount);
			return;
		}
	}
	throw new AccountNoMismatchException(); 
}

public void withDrawFromAccount(int cid, long accountNo, int amount) {
	if (this.CID != cid) {
		throw new CustomerIDMismatchException();
	}

	for (CurrentAccount cac : ca) {
		if (cac.getAccountNo() == accountNo) {
			cac.amountWithdraw(amount);
			return;
		}
	}
	for (SavingsAccount sac : sa) {
		if (sac.getAccountNo() == accountNo) {
			sac.amountWithdraw(amount);
			return;
		}
	}

	throw new AccountNoMismatchException(); 
}

public void showAccountBalances() {
	System.out.println("------------Balances For Customer:--------------");
    System.out.println(getcName()+": Your Accounts Balance Are :");
	for (CurrentAccount cac : ca) {
		System.out.println("Current Account NO:"+cac.getAccountNo()+" || Balance: "+cac.getAccBalance());
	}
	
	for (SavingsAccount sac : sa) {
		System.out.println("Saving Account No:"+sac.getAccountNo()+" || Balance: "+sac.getAccBalance());
	}

	System.out.println("---------------------------------------------");
}

public void showCustomerDetails(int cid) {
		boolean isFound=false;
	    // System.out.println("Name of The Customer:"+getName());
	    System.out.println("==============================================");
		System.out.println("Id Of The Customer:" +getCID());
	    if(ca.isEmpty() && sa.isEmpty())
	    {
	    	throw new AccountNotFoundException(); 
	    	}
	    else
	    {
	    	System.out.println("-----Current_Account_Details------");
	    	for (CurrentAccount cac : ca) {
				cac.CurrentAccountDetails();;
				isFound=true;
				break;
			}
            
	    	System.out.println("----Saving_Account_Details------");
			for (SavingsAccount sac : sa) {
				sac.savingsAccountDetails();
				isFound=true;
				break;
			}

	    }
	    if(isFound==false)
	    {
			throw new CustomerIDMismatchException();
	    }
	}

}
