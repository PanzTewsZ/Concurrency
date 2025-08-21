

public class BankAccount {
    //balance ให้เป็นเงินสตางค์
    private long balance;

    //method สำหรับการถอนเงิน
    public synchronized void depoit(long amount) {
        balance += amount;
    }

    public synchronized void withdraw(long amount) {
        if (balance >= amount) {
            balance -= amount;
        }
    }

    public long getBalance(){
        return this.balance;
    }
}

