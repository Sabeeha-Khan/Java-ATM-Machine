import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class OptionMenu extends Account{

    DecimalFormat moneyFormat =  new DecimalFormat("'R'###, ##0.00");
    HashMap<Integer,Integer> data = new HashMap<Integer,Integer>();

    public void getLogin() throws IOException{
        int x = 1;
        data.put(12345, 7863);
        data.put(56789, 1190);

        do {
            try {
                System.out.print("Enter your Customer Number: ");
                setCustomerNumber(input.nextInt());

                System.out.print("Enter your Pin Number: ");
                setPinNumber(input.nextInt());

            } catch (java.util.InputMismatchException e) {
                System.out.println("\nInvalid characters. Only Numbers.\n");
                input.nextLine();
                continue;
            }

            boolean validLogin = false;

            for (Map.Entry<Integer, Integer> entry : data.entrySet()) {

                if (entry.getKey() == getCustomerNumber() &&
                        entry.getValue() == getPinNumber()) {
                    validLogin = true;
                    break;
                }
            }
            if (validLogin) {
                x = 0;
                getAccountType();
            } else {
                System.out.println("\nWrong Customer Number or Pin Number.\n");
            }
        } while (x == 1);
    }

    public void getAccountType(){
        System.out.println("Select the account you wish to access: \n" +
                "Type 1 - Checking Account\n" +
                "Type 2 - Savings Account\n" +
                "Type 3 - Exit\n");

        System.out.print("Choice: ");
        int choice = input.nextInt();
        switch(choice) {
            case 1:
                getChecking();
                break;

            case 2:
                getSaving();
                break;

            case 3:
                System.out.println("Thank you for using this ATM");
                break;

            default:
                System.out.println("\n" + "Invalid choice" + "\n");
                getAccountType();
        }
    }

    public void getChecking(){
        System.out.println("Checking Account: ");
        System.out.println("Type 1 - View Balance");
        System.out.println("Type 2 - Withdraw Funds");
        System.out.println("Type 3 - Deposit Funds");
        System.out.println("Type 4 - Exit");
        System.out.println("Choice: ");
        int selection = input.nextInt();
        switch(selection) {
            case 1:
                System.out.println("Checking Account Balance: " + moneyFormat.format(getCheckingBalance()));
                getAccountType();
                break;

            case 2:
                getCheckingWithdrawInput();
                getAccountType();
                break;

            case 3:
                getCheckingDepositInput();
                getAccountType();
                break;

            case 4:
                System.out.println("Thank you for using this ATM");
                break;

            default:
                System.out.println("\n" + "Invalid choice" + "\n");
                getChecking();
        }

    }

    public void getSaving(){
        System.out.println("Saving Account: ");
        System.out.println("Type 1 - View Balance");
        System.out.println("Type 2 - Withdraw Funds");
        System.out.println("Type 3 - Deposit Funds");
        System.out.println("Type 4 - Exit");
        System.out.println("Choice: ");
        int selection = input.nextInt();
        switch(selection) {
            case 1:
                System.out.println("Saving Account Balance: " + moneyFormat.format(getSavingBalance()));
                getAccountType();
                break;

            case 2:
                getSavingWithdrawInput();
                getAccountType();
                break;

            case 3:
                getSavingDepositInput();
                getAccountType();
                break;

            case 4:
                System.out.println("Thank you for using this ATM");
                break;

            default:
                System.out.println("\n" + "Invalid choice" + "\n");
                getSaving();
        }

    }

}
