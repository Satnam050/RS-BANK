package model;


import java.util.ArrayList;

//this is the abstract base class that will contain abstract methods who implementation is based on current or savings
public abstract class Account {

    private static int currAccNoAvailable=100;


    //total accounts in bank and its getter
    private static int totalAccounts;

    public int getTotalAccounts(){
        return Account.totalAccounts;
    }

    private final int accNo;

    public int getAccNo(){
        return this.accNo;
    }

    private double balance;

    public Account(double initialDeposit){

        System.out.println("super constructor called");
        this.balance+=initialDeposit;
        totalAccounts+=1;
        this.accNo=currAccNoAvailable++;
        this.transactionHistory = new ArrayList<>(10);

    }


    public double getBalance() {
        return balance;
    }
    public void removeAmt(int amt){
        this.balance-=amt;
    }

    private ArrayList<Transaction> transactionHistory;


    //public constructor so that it can be called outside package as well


    //withdraw
    public boolean withdraw(int amt) {
        if(this.canDeduct(amt)){
            this.removeAmt(amt);
            return true;
        }
        return false;

    }


//deposit amount
    public boolean deposit(double amt){
        if(amt>0){
            this.balance+=amt;
            return true;

        }
        else return false;

    }

    //abstract methods based on account type

    public abstract String getAccountType();
    public abstract double calculateInterest();

    //checks whether this account can deduct given amt or not
    protected abstract  boolean canDeduct(double amt);



}
