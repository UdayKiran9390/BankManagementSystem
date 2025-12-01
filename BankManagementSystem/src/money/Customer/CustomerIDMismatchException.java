package money.Customer;

public class CustomerIDMismatchException extends RuntimeException{
@Override
public String toString() {
	return getClass()+" No Customer Found With This ID...";
}
}
