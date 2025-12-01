package money.Customer;

public class AccountNotFoundException extends RuntimeException {
	@Override
	public String toString() {
		return getClass()+" No Accounts Created Yet..";
	}

}
