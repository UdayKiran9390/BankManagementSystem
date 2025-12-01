package money.Customer;

public class AccountNoMismatchException extends RuntimeException {
@Override
public String toString() {
	return getClass()+" No Accounts Found...Please Check Your Account NO....";
}
}
