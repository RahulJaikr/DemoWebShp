package shop.test;

public class AbstarctionPaymentsEx {

	public static void main(String[] args) throws InvalidAmountException, InvalidCVVExcpetion {
		String payementmethod="Card";
		PaymentMethod pay = null;
		switch (payementmethod) {
		case "UPI":
			pay = new UPIPayment("Rahul@UPI", "mastan@UPI", 0d, "INR");
			break;
		case "Card":
			 pay = new CardPayment("Rahul", "1224324345435", "12/26",139, 12345.23, "INR");
			break;
		default:
			
			System.out.println("Wrong payment method");
			break;
		}
		

		pay.chargeamount();
		pay.printPaymentDetails();
	}

}

abstract class PaymentMethod {

	String payementId;
	Double amount;
	String currency;

	public PaymentMethod(Double amount, String currency) throws InvalidAmountException {
		
		if (amount <=0)
			throw new InvalidAmountException();
		
		this.amount = amount;
		this.currency = currency;
	}

	public abstract void chargeamount();

	public void printPaymentDetails()
	{
		System.out.println("PaymentID :" + payementId + " ,Amount :" + amount + ", Currency :" + currency);
	}

}

class InvalidAmountException  extends Exception{
	public  InvalidAmountException() {
		super("Entered amount is is less than or equal to 0, Please enter correct amount");
	}
}

class InvalidCVVExcpetion extends Exception{
	public InvalidCVVExcpetion()
	{
		super("Cvv is not fall under the 100 to 999 category ");
	}
}
class UPIPayment extends PaymentMethod {

	String fromUPIID;
	String toUPIID;

	public UPIPayment(String fromUPIId, String toUPIid, Double amount, String currency) throws InvalidAmountException {
		super(amount, currency);
		
		
		this.fromUPIID = fromUPIId;
		this.toUPIID = toUPIid;
	}

	@Override
	public void chargeamount() {
		this.payementId = "213233244";

		System.out.println("Payment from:" + fromUPIID + " toupi id:" + toUPIID + " sent amount :" + this.amount);

	}

}

class CardPayment extends PaymentMethod {

	private String cardHolderName;
	private String cardNumber;
	private String expirydate;
	private int cvv;

	public CardPayment(String cardHolderName, String cardNumber, String expirydate, int cvv, Double amount,
			String currency) throws InvalidAmountException, InvalidCVVExcpetion {
		super(amount, currency);
		if(cvv>=100 && cvv<=999) {
		}else {
			throw new InvalidCVVExcpetion();
		}
			
		this.cvv = cvv;
		this.cardHolderName = cardHolderName;
		this.cardNumber = cardNumber;
		this.expirydate = expirydate;
	}

	
	@Override
	public void chargeamount() {
		this.payementId = "13212121";
		System.out.println("Card details :" + cardHolderName + " card number :" + cardNumber);
	}

}
