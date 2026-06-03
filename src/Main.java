import Services.OpenNewAccountService;
import model.Account;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the RS Bank..");

        System.out.println("1. Savings");
        System.out.println("2. Current");
        System.out.print("Enter account type: ");

        int type = sc.nextInt();

        System.out.print("Initial amount: ");
        double amt = sc.nextDouble();

        Account ac = OpenNewAccountService.createAccount(type, amt);



        System.out.println(ac.getBalance());

        System.out.println(ac.getAccNo());


        }
    }
