package vn.edu.rikkei.session07.ex02;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.printf("| [Nạp tiền] +%,.2f VNĐ -> Thành công\n", amount);
            System.out.printf("| -> Số dư mới: %,.2f VNĐ\n", this.balance);
        } else {
            System.out.printf("| [Nạp tiền] +%,.2f VNĐ -> LỖI: Số tiền nạp không hợp lệ\n", amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.printf("| [Rút tiền] -%,.2f VNĐ -> Thành công\n", amount);
            System.out.printf("| -> Số dư hiện tại: %,.2f VNĐ\n", this.balance);
        } else if (amount > this.balance) {
            System.out.printf("| [Rút tiền] -%,.2f VNĐ -> LỖI: Số dư không đủ\n", amount);
        } else {
            System.out.printf("| [Rút tiền] -%,.2f VNĐ -> LỖI: Số tiền rút không hợp lệ\n", amount);
        }
    }

    public void displayBalance() {
        System.out.printf("Tài khoản: \"%s\", Chủ TK: \"%s\", Số dư đầu: %,.0f VNĐ\n",
                this.accountNumber, this.accountHolder, this.balance);
    }
}
