 import java.util.Scanner;

class Vehicle {
    String registrationNumber;
    double vehicleCost;
    double balanceLeft;
    double totalDeposits;
    double totalExpenses;

    public Vehicle(String registrationNumber, double vehicleCost, double balanceLeft) {
        this.registrationNumber = registrationNumber;
        this.vehicleCost = vehicleCost;
        this.balanceLeft = balanceLeft;
        this.totalDeposits = 0;
        this.totalExpenses = 0;
    }

    public void addDeposit(double amount) {
        totalDeposits += amount;
    }

    public void addExpense(double amount) {
        totalExpenses += amount;
    }

    public double calculateProfitOrLoss() {
        return totalDeposits - (vehicleCost + totalExpenses);
    }
}

class Bidder {
    String name;
    double bidAmount;

    public Bidder(String name, double bidAmount) {
        this.name = name;
        this.bidAmount = bidAmount;
    }
}

 class VehicleAuction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get vehicle details
        System.out.print("Enter vehicle registration number: ");
        String registrationNumber = scanner.nextLine();
        System.out.print("Enter vehicle cost: ");
        double vehicleCost = scanner.nextDouble();
        System.out.print("Enter balance left on vehicle: ");
        double balanceLeft = scanner.nextDouble();
        scanner.nextLine(); // Consume newline left-over

        Vehicle vehicle = new Vehicle(registrationNumber, vehicleCost, balanceLeft);

        // Get bidders
        Bidder[] bidders = new Bidder[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter bidder " + (i + 1) + " name: ");
            String name = scanner.nextLine();
            System.out.print("Enter bidder " + (i + 1) + " bid amount: ");
            double bidAmount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline left-over
            bidders[i] = new Bidder(name, bidAmount);
        }

        // Find highest bidder
        Bidder highestBidder = bidders[0];
        for (int i = 1; i < 3; i++) {
            if (bidders[i].bidAmount > highestBidder.bidAmount) {
                highestBidder = bidders[i];
            }
        }

        System.out.println("Highest bidder: " + highestBidder.name + " with a bid of " + highestBidder.bidAmount);

        // Clear balance
        System.out.print("Enter amount paid by highest bidder: ");
        double amountPaid = scanner.nextDouble();
        vehicle.addDeposit(amountPaid);
        if (amountPaid < balanceLeft) {
            System.out.println("Balance still owed: " + (balanceLeft - amountPaid));
        } else {
            System.out.println("Balance cleared.");
        }

        // Add expenses
        System.out.print("Enter total expenses incurred on vehicle: ");
        double expenses = scanner.nextDouble();
        vehicle.addExpense(expenses);

        // Calculate profit or loss
        double profitOrLoss = vehicle.calculateProfitOrLoss();
        if (profitOrLoss > 0) {
            System.out.println("Profit made: " + profitOrLoss);
        } else {
            System.out.println("Loss made: " + Math.abs(profitOrLoss));
        }

        // Display vehicle details
        System.out.println("Vehicle details:");
        System.out.println("Registration number: " + vehicle.registrationNumber);
        System.out.println("Vehicle cost: " + vehicle.vehicleCost);
        System.out.println("Balance left: " + vehicle.balanceLeft);
        System.out.println("Total deposits: " + vehicle.totalDeposits);
        System.out.println("Total expenses: " + vehicle.totalExpenses);
    }
}