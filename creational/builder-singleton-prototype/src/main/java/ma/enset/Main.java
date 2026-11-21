package ma.enset;

import ma.enset.model.AccountStatus;
import ma.enset.model.AccountType;
import ma.enset.model.BankAccount;
import ma.enset.model.Director;
import ma.enset.repository.AccountDao;
import ma.enset.repository.AccountDaoImpl;
import ma.enset.util.JsonSerialzer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        JsonSerialzer<BankAccount> jsonSerialzer = new JsonSerialzer<>();

      AccountDaoImpl accountDao = AccountDaoImpl.getInstance();

        System.out.println("+++++++++++++++ Test singleton ++++++++++++++");

        for (int i = 0; i < 10; i++){
            new Thread(() -> {
                accountDao.populateAccounts();

            }).start();
        }

        System.out.println("tapez un caractere");
        System.in.read();
        List<BankAccount> bankAccounts = accountDao.findAll();
        bankAccounts.stream().map(jsonSerialzer::serialize).forEach(System.out::println);



    }
}