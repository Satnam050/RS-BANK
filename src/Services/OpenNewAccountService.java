package Services;

import model.Account;
import model.CurrentAccount;
import model.SavingsAccount;

public class OpenNewAccountService {

    //this will be called by customer object and creates a new account of defined type for the user and returns the reference of that account to customer

    public static Account createAccount(int accType, double initialAmt) {


        Account newAccount;
        if (accType == 1) {
            //savings account

            newAccount = new SavingsAccount(initialAmt);
        } else {
            newAccount = new CurrentAccount(initialAmt);
        }
        return  newAccount;
    }
        //a custom exception for handling invalid input will be handled later

}
