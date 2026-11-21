package ma.enset.repository;

import ma.enset.model.AccountStatus;
import ma.enset.model.AccountType;
import ma.enset.model.BankAccount;
import ma.enset.model.Director;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public class AccountDaoImpl implements AccountDao {

    private Map<Long, BankAccount> accounts = new HashMap<>();
    private long accountsCount= 0;

    private static final AccountDaoImpl accountDaoImpl;
    static {
        System.out.println("========= pattern singleton ============");
        accountDaoImpl = new AccountDaoImpl();
    }
    private AccountDaoImpl() {}


    @Override
    public BankAccount save(BankAccount account) {
        Long accountId;
        synchronized (this) {
             accountId = ++accountsCount;
        }
        account.setAccountId(accountId);
        synchronized (this) {
            accounts.put(accountId, account);
        }
        return accounts.get(accountId);
    }

    @Override
    public List<BankAccount> findAll() {
        return accounts.values().stream().toList();
    }

    @Override
    public Optional<BankAccount> findById(Long id) {
        BankAccount account = accounts.get(id);
        if (account == null) {
            return Optional.empty();
        }
        return Optional.of(account);
    }

    @Override
    public List<BankAccount> searchAccounts(Predicate<BankAccount> predicate) {
        return accounts.values().stream().filter(predicate).toList();
    }

    @Override
    public BankAccount update(BankAccount account) {
        accounts.put(account.getAccountId(), account);
        return accounts.get(account.getAccountId());
    }

    @Override
    public void deleteById(Long id) {
        accounts.remove(id);
    }



   public void populateAccounts() {
        for (int i = 0; i< 10; i++ ) {
            BankAccount account = Director.Accountbuilder()
                    .accountStatus(Math.random() > 0.5? AccountStatus.ACTIVATED : AccountStatus.CREATED)
                    .accountType(Math.random() > 0.5? AccountType.SAVING_ACCOUNT : AccountType.CURRENT_ACCOUNT)
                    .currency(Math.random() > 0.5 ? "USD" : "MAD")
                    .balance(Math.random()*(150000))
                    .build();
            save(account);
        }

       System.out.println("Thread name :" + Thread.currentThread().getName());
       System.out.println("bank account size :" + accounts.size());
       System.out.println("accounts count :" + accountsCount);
    }

    public static AccountDaoImpl getInstance() {
        return accountDaoImpl;
    }
}
