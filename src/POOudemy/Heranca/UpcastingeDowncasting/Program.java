package POOudemy.Heranca.UpcastingeDowncasting;

import POOudemy.Heranca.Basico.Account;
import POOudemy.Heranca.Basico.BusinessAccount;
import POOudemy.Heranca.Basico.SavingsAccount;

public class Program {
    static void main(String[] args) {
        POOudemy.Heranca.Basico.Account acc = new POOudemy.Heranca.Basico.Account(1001, "Alex", 0.0);
        BusinessAccount bacc = new BusinessAccount(1002, "Maria", 0.0, 500.00);

        //UPCASTING
        POOudemy.Heranca.Basico.Account acc1 = bacc;
        POOudemy.Heranca.Basico.Account acc2 = new BusinessAccount(1003, "Bob", 0.0, 200.0);
        Account acc3 = new SavingsAccount(1004, "anna", 0.0, 0.01);

        //DOWNCASTING

        BusinessAccount acc4 = (BusinessAccount) acc2;
        acc4.loan(100.0);

        // BusinessAccount acc5 = (BusinessAccount) acc3;
        if(acc3 instanceof BusinessAccount){
            BusinessAccount acc5 = (BusinessAccount) acc3;
            acc5.loan(200.0);
            System.out.println("Loan!");
        }
        if(acc instanceof SavingsAccount){
            SavingsAccount acc5 = (SavingsAccount) acc3;
            acc5.updateBalance();
            System.out.println("Update!");
        }


    }
}
