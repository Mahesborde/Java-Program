import java.util.*;

abstract class BankDetail {

    public abstract void Withdrawl(int withdrawl);

    public abstract void Deposite(int amount);

    public abstract void getBalance(int balance);

    public void getDetails(int pin) {

        String name = "Ram";
        String AccNo = "XXXXXXXXX1234";
        System.out.println("\nAccount Holder Name: " + name + "\nAccount No: " + AccNo
                + "\nAccount Type: Saving Account" + "\nPIN: " + pin);
    }

}

class SavingAccount extends BankDetail {
    public void Deposite(int amount) {
        System.out.println("Deposited: " + amount);
    }

    public void Withdrawl(int withdrawl) {
        System.out.println("Withdrawl Successfully: " + withdrawl);
    }

    public void getBalance(int balance) {
        System.out.println("Total Amount: " + balance);
    }

}

class CurrentAccount extends BankDetail {
    public void Deposite(int amount) {
        System.out.println("Deposited: " + amount);
    }

    public void Withdrawl(int withdrawl) {
        System.out.println("Withdrawl Successfully: " + withdrawl);
    }

    public void getBalance(int balance) {
        System.out.println("Total Amount: " + balance);
    }

}

public class BankAccount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 0, pin = 0, amount = 0, withdrawl = 0, ch;
        System.out.println("----Banking System----");
        System.out.println("1.Saving Account\n2.Current Account");
        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            SavingAccount account = new SavingAccount();
            System.out.println("\n---Saving Account---");
            System.out.println("1.Check Details\n2.Deposite Amount\n3.Withdrawl Amount\n4.Check Balance");
            System.out.println("Enter Choice: ");
            ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Enter Your PIN (To get Details): ");
                pin = sc.nextInt();
                account.getDetails(pin);

            } else if (ch == 2) {
                System.out.print("\nDeposite Amount: ");
                amount = sc.nextInt();
                account.Deposite(amount);
            }

            else if (ch == 3) {
                System.out.print("\nWithdrawl Amount: ");
                withdrawl = sc.nextInt();
                account.Withdrawl(withdrawl);
            }

            else if (ch == 4) {
                balance = amount - withdrawl;
                System.out.print("\nTotal Balance: ");
                account.getBalance(balance);
            }
        }

        else if (choice == 2) {
            CurrentAccount account = new CurrentAccount();
            System.out.println("\n---Current Account---");
            System.out.println("1.Check Details\n2.Deposite Amount\n3.Withdrawl Amount\n4.Check Balance");
            System.out.println("Enter Choice: ");
            ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Enter Your PIN (To get Details): ");
                pin = sc.nextInt();
                account.getDetails(pin);

            } else if (ch == 2) {
                System.out.print("\nDeposite Amount: ");
                amount = sc.nextInt();
                account.Deposite(amount);
            }

            else if (ch == 3) {
                System.out.print("\nWithdrawl Amount: ");
                withdrawl = sc.nextInt();
                account.Withdrawl(withdrawl);
            }

            else if (ch == 4) {
                balance = amount - withdrawl;
                System.out.print("\nTotal Balance: ");
                account.getBalance(balance);
            }

        }
        sc.close();
    }
}
