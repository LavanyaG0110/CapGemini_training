package assignmnet1;
import java.util.*;

abstract class Loan {
    double loanAmount;
    int creditScore;

    Loan(double loanAmount, int creditScore) {
        this.loanAmount = loanAmount;
        this.creditScore = creditScore;
    }
void applyLoan() {
    checkEligibility();
    calculateEMI();
    approveLoan();
}

abstract void checkEligibility();
abstract void calculateEMI();
void approveLoan() {
    System.out.println("Loan approved");
}}
class HomeLoan extends Loan {

    HomeLoan(double loanAmount, int creditScore) {
        super(loanAmount, creditScore);
    }

    void checkEligibility() {
        if (creditScore >= 700) {
            System.out.println("Eligible for home loan");
        } else {
            System.out.println("Not Eligible for loan");
        }
    }
    void calculateEMI() {
        System.out.println("EMI calculated for home loan");
    }}
    class EducationLoan extends Loan {

        EducationLoan(double loanAmount, int creditScore) {
            super(loanAmount, creditScore);
        }

        void checkEligibility() {
            System.out.println("Eligible for education loan");
        }

        void calculateEMI() {
            System.out.println("EMI calculated for education loan");
        }
    }
    class PersonalLoan extends Loan {

        PersonalLoan(double loanAmount, int creditScore) {
            super(loanAmount, creditScore);
        }

        void checkEligibility() {
            System.out.println("Eligibile for personal loan");
        }

        void calculateEMI() {
            System.out.println("EMI calculated for personal loan");
        }
    }
public class Oops_abstraction {
	public static void main(String[] args) {

        Loan loan = new HomeLoan(2000000, 780);

        loan.applyLoan();
    }
}



