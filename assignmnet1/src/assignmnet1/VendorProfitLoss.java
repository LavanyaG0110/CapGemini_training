package assignmnet1;

import java.util.Scanner;

public class VendorProfitLoss {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total resource hours: ");
        double resourceHours = sc.nextDouble();

        System.out.print("Enter rate per hour: ");
        double ratePerHour = sc.nextDouble();

        double resourceRevenue = resourceHours * ratePerHour;
        double resourceCost = resourceRevenue;

        System.out.print("Enter hardware cost: ");
        double hardwareCost = sc.nextDouble();

        System.out.print("Is hardware cost borne by client (true/false): ");
        boolean hardwareBorneByClient = sc.nextBoolean();

        double hardwareRevenue = hardwareBorneByClient
                ? hardwareCost * 0.30
                : 0.0;

        System.out.print("Enter software license cost: ");
        double softwareCost = sc.nextDouble();

        System.out.print("Is software cost borne by client (true/false): ");
        boolean softwareBorneByClient = sc.nextBoolean();

        double softwareRevenue = 0.0;

        if (softwareBorneByClient) {
            System.out.print("Is software proprietary/infrequent (true/false): ");
            boolean proprietary = sc.nextBoolean();

            softwareRevenue = proprietary
                    ? softwareCost
                    : softwareCost * 0.50;
        }

        System.out.print("Enter consultant hours: ");
        double consultantHours = sc.nextDouble();

        System.out.print("Enter consultant rate per hour: ");
        double consultantRate = sc.nextDouble();

        double consultantCost = consultantHours * consultantRate;

        double totalClientPayment = resourceRevenue + hardwareRevenue + softwareRevenue;

        double totalVendorCost = resourceCost + hardwareCost + softwareCost + consultantCost;

        double profitOrLoss = totalClientPayment - totalVendorCost;

        
        System.out.println("Client Payment: Rs" + totalClientPayment);
        System.out.println("Vendor Cost: Rs" + totalVendorCost);

        if (profitOrLoss > 0) {
            System.out.println("Profit: Rs" + profitOrLoss);
        } else if (profitOrLoss < 0) {
            System.out.println("Loss: Rs" + Math.abs(profitOrLoss));
        } else {
            System.out.println("No Profit No Loss");
        }

        sc.close();
    }
}
