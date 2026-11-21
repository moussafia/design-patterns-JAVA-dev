package ma.enset;

import ma.enset.model.*;

public class PrototypeTest {
    public static void main(String[] args) {
        System.out.println("+++++++++++ pattern prototype ++++++++++++");

        BankAccount bankAccount1 = Director.Accountbuilder()
                .accountId(1L)
                .accountStatus(AccountStatus.ACTIVATED)
                .accountType(AccountType.CURRENT_ACCOUNT)
                .currency("MAD")
                .balance(Math.random()*(150000))
                .customer(new Customer(1L, "mohammed"))
                .build();

        BankAccount bankAccount2 = bankAccount1;
        BankAccount bankAccount3 = bankAccount1.clone();
        System.out.println("Bank Account 1 :" + bankAccount1);
        System.out.println("Bank Account 2 :" + bankAccount2);
        System.out.println("Bank Account 3 :" + bankAccount3);

        bankAccount1.setAccountId(3L);
        bankAccount1.setCustomer(new Customer(3L, "bilal"));
        System.out.println("----------------------------------");
        System.out.println("Bank Account 1 :" + bankAccount1);
        System.out.println("Bank Account 2 :" + bankAccount2);
        System.out.println("Bank Account 3 :" + bankAccount3);

    }
}
