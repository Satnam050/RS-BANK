package model;

public class CurrentAccount extends  Account{

    private static final int minBalance = 5000;

    public CurrentAccount(double initialDeposit) {
        super(initialDeposit);
    }

    @Override
    public boolean canDeduct(double amt){
        return !(this.getBalance() - amt < minBalance);
    }




    @Override
    public String getAccountType() {
        return "Current";
    }

    @Override
    public double calculateInterest() {
        return this.getBalance()*8/100;
    }
}
