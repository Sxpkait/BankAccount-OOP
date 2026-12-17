public class BankAcc {

    private String accountNumber; // เลขบัญชี (ใช้ String เพราะอาจขึ้นต้นด้วย 0 และไม่เอาไปคำนวณ)
    private String accountName; // ชื่อเจ้าของบัญชี
    private double balance; // ยอดเงินในบัญชี

    public BankAcc(String accountNumber, String accountName, double balance) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = balance;
    }

    public void deposit(double amount) { // ฝากเงิน
        if (amount > 0) {
            balance = balance + amount;
            System.out.println(accountName + " ฝาก " + amount + " บาท");
        } else {
            System.out.println("จำนวนเงินที่ฝากต้องมากกว่า 0");
        }
    }

    public void withdraw(double amount) { // ถอนเงิน
        if (amount > balance) { // ไม่อนุญาตให้ถอนเกินยอดเงินที่มีอยู่
            System.out.println(accountName + " ถอนไม่ได้ ยอดเงินไม่พอ");
        } else if (amount <= 0) {
            System.out.println("จำนวนเงินที่ถอนต้องมากกว่า 0");
        } else {
            balance = balance - amount;
            System.out.println(accountName + " ถอน " + amount + " บาท");
        }
    }

    public double getBalance() { // ดูยอดเงิน
        return balance;
    }

    public void displayInfo() {
        System.out.println("Account No " + accountNumber); // บรรทัดที่เพิ่ม
        System.out.println("Name " + accountName);
        System.out.println("Balance " + getBalance());
    }
}