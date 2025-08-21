public class Withdrawer implements Runnable {
    
    BankAccount tmp; // เก็บที่ไหน
    long Value; // จำนวนเงินที่ฝาก
    int round; //รอบการฝาก

    public Withdrawer(BankAccount tmp, long Value, int round) {
        this.tmp = tmp;
        this.Value = Value;
        this.round = round;
    }


    @Override
    public void run() {
        for (int i = 0; i <round ; i++) {
            tmp.withdraw(Value);
        }
    }
    
}
