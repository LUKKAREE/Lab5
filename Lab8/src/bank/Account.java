package bank;

public class Account {

    Member user;
    String account;
    double accountBalance;

    public void setAccountID(String id) {
        account = id;
    }

    public String getAccountID() {
        return account;
    }

    public void setBalance(double balance) {
        accountBalance = balance;
    }

    public double getBalance() {
        return accountBalance;
    }

    public void setMember(Member member) {
        user = member;
    }

    public Member getMember() {
        return user;
    }

}
