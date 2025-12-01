package money.Account;

public class InSufficientBalanceException extends RuntimeException{
@Override
public String toString() {
	return getClass()+" enter valid amount";
}
}
