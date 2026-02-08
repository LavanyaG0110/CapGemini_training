package assignmnet1;
import java.util.*;


interface Discount {
    void calculateDiscount(double amount);
    void validateCoupon(boolean couponApplied);
    void applyFinalPrice();
}
class PremiumCustomer implements Discount {

    double finalAmount;

    public void calculateDiscount(double amount) {
        finalAmount = amount - (amount * 0.20);
        System.out.println("Premium discount applied");
    }

    public void validateCoupon(boolean couponApplied) {
        if (couponApplied) {
            finalAmount = finalAmount - 500;
            System.out.println("Additional coupon discount applied");
        }
    }

    public void applyFinalPrice() {
        System.out.println("Final payable amount: Rs" + finalAmount);
    }
}
class RegularCustomer implements Discount {

    double finalAmount;

    public void calculateDiscount(double amount) {
        finalAmount = amount - (amount * 0.10);
        System.out.println("Regular discount applied");
    }

    public void validateCoupon(boolean couponApplied) {
        if (couponApplied) {
            finalAmount = finalAmount - 200;
            System.out.println("Coupon discount applied");
        }
    }
    public void applyFinalPrice() {
        System.out.println("Final payable amount: Rs" + finalAmount);
    }
}
class CorporateCustomer implements Discount {

    double finalAmount;

    public void calculateDiscount(double amount) {
        finalAmount = amount - (amount * 0.30);
        System.out.println("Corporate discount applied");
    }

    public void validateCoupon(boolean couponApplied) {
        System.out.println("Coupons not applicable for corporate customers");
    }

    public void applyFinalPrice() {
        System.out.println("Final payable amount: Rs" + finalAmount);
    }
}


public class Oops_poly {
	public static void main(String[] args) {

        Discount customer = new PremiumCustomer();

        double orderAmount = 10000;
        boolean couponApplied = true;

        customer.calculateDiscount(orderAmount);
        customer.validateCoupon(couponApplied);
        customer.applyFinalPrice();
    }
}
