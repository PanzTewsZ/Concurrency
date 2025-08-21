import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        //คนฝาก
        for (int i = 0; i < 3; i++) {
            Thread x = new Thread(new Depositor(a, 100 , 10000));
            t.add(x);
        }
        
        //คนถอน
        for (int i = 0; i < 3; i++) {
            Thread x = new Thread(new Withdrawer(a, 100 , 10000));
            t.add(x);
        }

        //Start ทำงาน
        for (Thread thread : t) {
            thread.start();
       }

        //รอให้ thread ทำงานเสร็จ
        try {
            for (Thread thread : t) {
                thread.join();
            }
        } catch (Exception e) {
           System.out.println(e);
        }

        System.out.println("Expected balance: " + (100 * 3 * 10000 - 100 * 3 * 10000));
        System.out.println("Real Value = " + a.getBalance());

    }
}
