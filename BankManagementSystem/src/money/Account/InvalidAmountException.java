package money.Account;

public class InvalidAmountException extends RuntimeException {
@Override
public String toString() {
	return getClass()+" enter the valid amount";
}
}
