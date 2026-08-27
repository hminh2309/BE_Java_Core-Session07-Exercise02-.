package vn.edu.rikkei.session07.ex02;

public class Main {
    public static void main(String[] args) {
        // --- THỬ NGHIỆM GIAO DỊCH BANK ACCOUNT ---

        BankAccount account = new BankAccount("ACC-999", "Nguyễn Văn An", 5000000);

        System.out.println("+---------------------------------------------------------------+");
        System.out.println("|                  NHẬT KÝ GIAO DỊCH RIKKEI BANK                |");
        System.out.println("+---------------------------------------------------------------+");

        account.deposit(2500000);
        System.out.println("|---------------------------------------------------------------|");

        account.withdraw(10000000);
        System.out.println("|---------------------------------------------------------------|");

        account.withdraw(3000000);

        System.out.println("+---------------------------------------------------------------+");
    }
}
