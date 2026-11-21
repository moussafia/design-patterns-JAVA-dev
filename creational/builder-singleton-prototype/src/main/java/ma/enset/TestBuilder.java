package ma.enset;

import ma.enset.model.AccountStatus;
import ma.enset.model.BankAccount;
import ma.enset.repository.AccountDaoImpl;
import ma.enset.util.JsonSerialzer;

import java.util.List;

public class TestBuilder {
    public static void main(String[] args) {

        JsonSerialzer<BankAccount> jsonSerialzer = new JsonSerialzer<>();

        AccountDaoImpl accountDao = AccountDaoImpl.getInstance();
        accountDao.populateAccounts();
        List<BankAccount> bankAccounts = accountDao.findAll();
        bankAccounts.stream().map(jsonSerialzer::serialize).forEach(System.out::println);

        System.out.println("+++++++++++++++ Activated Account ++++++++++++++");
        List<BankAccount> activatedAccounts = accountDao.searchAccounts(
                a -> a.getAccountStatus().equals(AccountStatus.ACTIVATED)
        );
        activatedAccounts.stream().map(jsonSerialzer::serialize).forEach(System.out::println);


    }
}
