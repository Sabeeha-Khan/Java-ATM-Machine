import java.text.DecimalFormat;
import java.util.Scanner;
public class Account {
    protected Scanner input = new Scanner(System.in);
    DecimalFormat moneyFormat = new DecimalFormat("'R' ###,##0.00");
    private int customerNumber;
    private int pinNumber;
    private double checkingBalance = 0;
    private double savingBalance = 0;

    public void setCustomerNumber(int customerNumber){
        this.customerNumber = customerNumber;
    }

    public int getCustomerNumber(){
        return customerNumber;
    }

    public void setPinNumber(int pinNumber){
        this.pinNumber = pinNumber;
    }

    public int getPinNumber(){
        return pinNumber;
    }

    public double getCheckingBalance(){
        return checkingBalance;
    }

    public double getSavingBalance(){
        return savingBalance;
    }

    public double calcCheckingWithdraw(double amount){
        if(amount>0) {
            checkingBalance = checkingBalance - amount;
        }
        return checkingBalance;
    }

    public double calcSavingWithdraw(double amount){
        if(amount > 0) {
            savingBalance = savingBalance - amount;
        }
        return savingBalance;
    }

    public void getCheckingWithdrawInput(){
        System.out.println("Checking Account Balance: " + moneyFormat.format(checkingBalance));
        System.out.println("Amount to withdraw: ");
        double amount = input.nextDouble();

        if(amount > 0 && (checkingBalance - amount)>=0) {
            calcCheckingWithdraw(amount);
            System.out.println("New Balance: " + moneyFormat.format(checkingBalance));
        } else{
            System.out.println("Balance cannot be negative\n");
        }
    }

    public void getCheckingDepositInput(){
        System.out.println("Checking Account Balance: " + moneyFormat.format(checkingBalance));
        System.out.print("Amount to deposit: ");
        double amount  = input.nextDouble();

        if(amount > 0){
            checkingBalance += amount;
        } else{
            System.out.println("Deposit must be greater than zero\n");
        }
    }

    public void getSavingWithdrawInput(){
        System.out.println("Saving Account Balance: " + moneyFormat.format(savingBalance));
        System.out.println("Amount to withdraw: ");
        double amount = input.nextDouble();

        if(amount > 0 && (savingBalance - amount)>=0) {
            calcSavingWithdraw(amount);
            System.out.println("New Balance: " + moneyFormat.format(savingBalance));
        } else{
            System.out.println("Balance cannot be negative\n");
        }

    }

    public void getSavingDepositInput(){
        System.out.println("Saving Account Balance: " + moneyFormat.format(savingBalance));
        System.out.print("Amount to deposit: ");
        double amount  = input.nextDouble();

        if(amount > 0){
            savingBalance += amount;
        } else{
            System.out.println("Deposit must be greater than zero\n");
        }
    }

}

