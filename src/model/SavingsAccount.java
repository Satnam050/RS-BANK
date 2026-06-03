package model;

public class SavingsAccount extends  Account{



    private static final int minBalance = 3000;

    public SavingsAccount(double initialDeposit) {
        super(initialDeposit);
    }

    public boolean canDeduct(double amt){
       return !(this.getBalance() - amt < minBalance);
   }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public double calculateInterest() {
        return (this.getBalance()*5)/100;
    }
}
