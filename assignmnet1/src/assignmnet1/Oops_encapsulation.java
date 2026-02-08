package assignmnet1;
import java.util.*;

    class DigitalWallet {
	private final String linkedbankacc;
	private double balance;
	private double dailylimit;
	public DigitalWallet (String bankacc) {
		this.linkedbankacc=bankacc;
	}
	public void addMoney(double amount){
		if(amount<=0)
			return;
		balance+=amount;
	}
	public void setDailyLimit(double limit) {
        if (limit <= 0)
        	return;
        dailylimit = limit;
    }
	public void transferMoney(double amount) {
		if (amount > dailylimit) {
		    System.out.println("Daily limit exceeded → Transfer failed");
		    System.out.println("Wallet balance remains unchanged");
            System.out.println("Transaction marked as failed");

		} else if (amount > balance) {
		    System.out.println("Insufficient balance → Transfer failed");
		    System.out.println("Wallet balance remains unchanged");
            System.out.println("Transaction marked as failed");

		} else {
		    balance -= amount;
		    System.out.println("Rs" + amount + " Transfer successful");
		}

	}
	 public double checkBalance() {
	        return balance;
	    }
	 public String getLinkedBankAccount() {
	        return "XXXXXX" + linkedbankacc.substring(linkedbankacc.length() - 4);
	    }
}

public class Oops_encapsulation{
	public static void main (String args[]) {
		DigitalWallet d1=new DigitalWallet("SBI123456799");
		d1.addMoney(10000);
        d1.setDailyLimit(5000);
        d1.transferMoney(6000);
        
		
	}
}
