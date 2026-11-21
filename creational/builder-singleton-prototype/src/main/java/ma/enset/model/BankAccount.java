package ma.enset.model;

public class BankAccount implements Cloneable {
    private Long accountId;
    private double balance;
    private String currency;
    private AccountType accountType;
    private AccountStatus accountStatus;
    private Customer customer;

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public BankAccount() {
    }

    public BankAccount(Long accountId, double balance, String currency, AccountType accountType, AccountStatus accountStatus, Customer customer) {
        this.accountId = accountId;
        this.balance = balance;
        this.currency = currency;
        this.accountType = accountType;
        this.accountStatus = accountStatus;
        this.customer = customer;
    }

    public Long getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountId=" + accountId +
                ", balance=" + balance +
                ", currency='" + currency + '\'' +
                ", accountType=" + accountType +
                ", accountStatus=" + accountStatus +
                ", customer=" + customer +
                '}';
    }

    @Override
    public BankAccount clone() {
        try {
            BankAccount bankAccount = (BankAccount) super.clone();
            bankAccount.setCustomer(this.customer.clone());
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return bankAccount;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }


    public static class AccountBuilder {

        private BankAccount bankAccount = new BankAccount();
        public AccountBuilder accountId(Long id) {
            bankAccount.accountId = id;
            return this;
        }
        public AccountBuilder accountType(AccountType accountType) {
            bankAccount.accountType = accountType;
            return this;
        }
        public AccountBuilder accountStatus(AccountStatus accountStatus) {
            bankAccount.accountStatus = accountStatus;
            return this;
        }
        public AccountBuilder balance(double balance) {
            bankAccount.balance = balance;
            return this;
        }
        public AccountBuilder currency(String currency) {
            bankAccount.currency = currency;
            return this;
        }

        public AccountBuilder customer(Customer customer) {
            bankAccount.customer = customer;
            return this;
        }

        public BankAccount build() {
            return bankAccount;
        }
    }
}
