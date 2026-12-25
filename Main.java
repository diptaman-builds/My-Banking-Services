
import java.util.Scanner;

public class Main {
    public static void main(String[] aregs) {
        boolean infiniteLoop = true;
        double[] accountBalance = new double[1000];

        String[] accountName = new String[1000];
        int option, size = 100;
        Scanner sc = new Scanner(System.in);

        while (infiniteLoop) {
            System.out.println("==========================================");
            System.out.println("        Welcome to the Banking App        ");
            System.out.println("==========================================");
            System.out.println("");

            System.out.println("Banking Menu :");
            System.out.println("");

            System.out.println("Select Any One Option From Below :");
            System.out.println("");

            System.out.println("1. Add Customer Account");
            System.out.println("2. Change Customer Name");
            System.out.println("3. Check Customer Account Balance");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money");
            System.out.println("7. Search Account Details");
            System.out.println("8. Summary of All Customer Accounts");
            System.out.println("9. Exit");
            System.out.println("==========================================");

            System.out.println("");
            System.out.println("");

            // Prompt user for input
            System.out.print("Enter Your Option To Proceed Ahead : ");
            option = sc.nextInt();
            // Process user input
            if (option == 1) {
                System.out.println("\n----------- Add Customer Account -----------");
                sc.nextLine();
                System.out.print("\nEnter Customer Name : ");
                String name = sc.nextLine().trim();
                accountName[size] = name;

                System.out.println("\nEnter Opening Balance : ");
                double openingBalance = sc.nextDouble();
                accountBalance[size] = openingBalance;

                if (openingBalance < 0) {
                    System.out.println("\nPlease enter a valid opening balance (non-negative)!\n");
                    sc.nextLine(); // Clear the invalid input
                    continue; // Skip the rest of the loop and prompt again
                }

                System.out.println("\nCustomer Account Added Successfully !\n");

                System.out.println("Your Account Details : \n");
                System.out.println("Account Number  : " + (size));
                System.out.println("Account Name    : " + accountName[size]);
                System.out.println("Account Balance : " + accountBalance[size] + " BDT only\n");

                System.out.println("-----------------------------------------------------");
                size = size + 1;
            } else if (option == 2) {
                System.out.println("\n----------- Change Customer Name -----------");
                System.out.print("\nEnter Customer Account Number : ");

                int accountIndex;
                String temp;

                accountIndex = sc.nextInt();
                sc.nextLine();

                if (accountIndex > size) {
                    System.out.println("\nInvalid Account Number !\n");
                    System.out.println("Terminating the Program !..... \n");
                } else {
                    temp = accountName[accountIndex];
                    System.out.print("\nEnter New Customer Name : ");
                    String newName = sc.nextLine().trim();
                    accountName[accountIndex] = newName;
                    System.out
                            .println("\n Customer Name Updated Successfully From " + temp + " To " + newName + "! \n");
                }
                System.out.println("======================================================");
            } else if (option == 3) {
                System.out.println("\n----------- Check Customer Account Balance -----------");
                System.out.print("\nEnter Customer Account Number : ");
                int accountIndex;
                accountIndex = sc.nextInt();

                if (accountIndex > size) {
                    System.out.println("\nInvalid Account Number !\n");
                    System.out.println("Terminating the Program !..... \n");
                } else {
                    System.out.println("Account Number  : " + accountIndex);
                    System.out.println("Account Name    : " + accountName[accountIndex]);
                    System.out.println("Current Balance : " + accountBalance[accountIndex] + " BDT only\n");
                }
                System.out.println("======================================================");
            } else if (option == 4) {
                System.out.println("\n----------- Deposit Money ------------");
                System.out.print("\nEnter Customer Account Number : ");
                int accNoDeposit = sc.nextInt();
                sc.nextLine();

                if (accNoDeposit > size) {
                    System.out.println("\nInvalid Account Number !\n");
                    System.out.println("Terminating The Program !..... \n");
                    break;
                }

                System.out.print("Enter Amount to Deposit (BDT) : ");
                double depositAmt = sc.nextDouble();
                sc.nextLine();

                if (depositAmt <= 0) {
                    System.out.println("\nDeposit amount must be greater than 0!\n");
                    break;
                }

                accountBalance[accNoDeposit] += depositAmt;
                System.out.println("\nDeposit Successful!");
                System.out.println("Account Name    : " + accountName[accNoDeposit]);
                System.out.println("Updated Balance : " + accountBalance[accNoDeposit] + " BDT only\n");
                System.out.println("======================================================");
            } else if (option == 5) {
                System.out.println("\n----------- Withdraw Money ----------- ");
                System.out.print("\nEnter Customer Account Number : ");
                int accNoWithdraw = sc.nextInt();
                sc.nextLine();

                if (accNoWithdraw > size) {
                    System.out.println("\nInvalid Account Number !\n");
                    System.out.println("Terminating The Program !..... \n");
                    break;
                }

                System.out.print("Enter Amount to Withdraw (BDT) : ");
                double withdrawAmt = sc.nextDouble();
                sc.nextLine();

                if (withdrawAmt <= 0) {
                    System.out.println("\nWithdraw amount must be greater than 0!\n");
                    break;
                }

                accountBalance[accNoWithdraw] -= withdrawAmt;
                System.out.println("\nWithdrawal Successful!");
                System.out.println("Account Name    : " + accountName[accNoWithdraw]);
                System.out.println("Updated Balance : " + accountBalance[accNoWithdraw] + " BDT only\n");
                System.out.println("======================================================");
            } else if (option == 6) {
                System.out.println("\n----------- Transfer Money -----------");
                
                System.out.print("\nEnter Sender Account Number   : ");
                int senderAcc = sc.nextInt();
                System.out.print("\nEnter Receiver Account Number : ");
                int receiverAcc = sc.nextInt();
                sc.nextLine();

                if (senderAcc > size || receiverAcc > size) {
                    System.out.println("\nInvalid Sender or Receiver Account Number!\n");
                    break;
                }

                if (senderAcc == receiverAcc) {
                    System.out.println("\nCannot transfer to the same account!\n");
                    break;
                }

                System.out.print("\nEnter Amount to Transfer (BDT) : ");
                double transferAmt = sc.nextDouble();
                sc.nextLine();

                if (transferAmt <= 0) {
                    System.out.println("\nTransfer amount must be greater than 0!\n");
                } else if (transferAmt > accountBalance[senderAcc]) {
                    System.out.println("\nInsufficient Balance in Sender Account! Available: "
                            + accountBalance[senderAcc] + " BDT\n");
                } else {
                    accountBalance[senderAcc] -= transferAmt;
                    accountBalance[receiverAcc] += transferAmt;
                    System.out.println("\nMoney has been transferred successfully!");
                    System.out.println("Transferred " + transferAmt + " BDT from Account " + senderAcc + " to Account "
                            + receiverAcc + ".");
                    System.out.println("");

                    System.out.println("\nHere is The Current Account Balance Condition of Both Accounts : \n");
                    System.out.println("Sender New Balance   : " + accountBalance[senderAcc] + " BDT only");
                    System.out.println("Receiver New Balance : " + accountBalance[receiverAcc] + " BDT only\n");
                }
            } else if (option == 7) {
                System.out.println("\n----------- Search Account Details -----------");
                System.out.print("Enter Customer Account Number : ");
                int accNoSearch = sc.nextInt();
                sc.nextLine();

                if (accNoSearch > size) {
                    System.out.println("\n Invalid Account Number !\n");
                    System.out.println("Terminating the Program !..... \n");
                    break;
                }

                System.out.println("\nAccount Number  : " + accNoSearch);
                System.out.println("Account Name    : " + accountName[accNoSearch]);
                System.out.println("Current Balance : " + accountBalance[accNoSearch] + " BDT only\n");
            } else if (option == 8) {
                System.out.println("\n----------- Summary of All Customer Accounts -----------");
                for (int i = 0; i < size; i++) {
                    if (accountName[i] != null) {
                        System.out.println("Account Number  : " + i);
                        System.out.println("Account Name    : " + accountName[i]);
                        System.out.println("Current Balance : " + accountBalance[i] + " BDT only\n");
                    }
                }
            } else if (option == 9) {
                System.out.println("\nExiting the Banking App. Thank you for using our services!");
                infiniteLoop = false;
            } else {
                System.out.println("\n Invalid Option ! Please Choose Your Option Between '1' to '9'\n");
                System.out.println("Terminating the Program !..... \n");
                System.out.println("Developed & Maintained By : Diptaman Das \n");
                System.out.println("Thank You For Using The Banking App !\n Built With ♥ in Bangladesh \n");
                infiniteLoop = false;
            }
        }
        sc.close();
    }
}