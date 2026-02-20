package Week3Array_and_String;

import week03.invoice.Invoice;
import java.util.Scanner;

public class task15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many invoices do you want to enter? ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Invoice[] invoices = new Invoice[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for invoice #" + (i + 1));

            System.out.print("Part Number: ");
            String partNumber = scanner.nextLine();

            System.out.print("Part Description: ");
            String partDescription = scanner.nextLine();

            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();

            System.out.print("Price per item: ");
            double pricePerItem = scanner.nextDouble();
            scanner.nextLine(); // consume newline

            // Create Invoice object and store in array
            invoices[i] = new Invoice(partNumber, partDescription, quantity, pricePerItem);
        }

        // Display all invoices with calculated amounts
        System.out.println("\n----- Invoice Summary -----");
        for (int i = 0; i < n; i++) {
            Invoice inv = invoices[i];
            System.out.println("Invoice #" + (i + 1));
            System.out.println("Part Number: " + inv.getPartNumber());
            System.out.println("Description: " + inv.getPartDescription());
            System.out.println("Quantity: " + inv.getQuantity());
            System.out.println("Price per item: $" + inv.getPricePerItem());
            System.out.println("Total Amount: $" + inv.getInvoiceAmount());
            System.out.println("---------------------------");
        }

        scanner.close();
    }
}