public class BankAccDemo {
    public static void main(String[] args) {
        BankAcc account1 = new BankAcc("001-1-23456-7", "Alice", 1000); // ใส่เลขบัญชีเป็นค่าแรก
        BankAcc account2 = new BankAcc("002-2-34567-8", "Bob", 500);
        BankAcc account3 = new BankAcc("003-3-45678-9", "Fill", 2000);

        account1.deposit(500);
        account2.withdraw(800); // เกินยอด ถอนไม่ได้
        account3.withdraw(300);

        System.out.println("-------------");
        account1.displayInfo();
        System.out.println("-------------");
        account2.displayInfo();
        System.out.println("-------------");
        account3.displayInfo();
    }
}