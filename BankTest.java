import java.util.ArrayList;

public class BankTest {
    
    public static void main(String[] args) {
        
        BankAccount b = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        int deposit_num = 3;
        int withdraw_num = 3;
        int value = 100;
        int round = 10000;

        //สร้างคนฝาก
        for(int i=0; i<deposit_num;i++) {
            Thread x = new Thread(new Depositor(b, value, round));
            t.add(x);
        } 

        //สร้างคนถอน
        for(int i=0; i<withdraw_num;i++) {
            Thread y = new Thread(new Withdraw(b, value, round));
            t.add(y);
        } 
        
        //สั่งโปรแกรมทำงาน
        for (Thread thread : t) {
            thread.start();
        }

        //รอโปรแกรมทำงานเสร็จทั้งหมด
        try {
            for (Thread thread : t) {
                thread.join();
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Expected value : "+(deposit_num-withdraw_num)*value*round);
        System.out.println("Real value : "+b.getBalance());
    }
}
