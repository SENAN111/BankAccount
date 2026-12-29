
public class Main {
    public static void main(String[] args)
    {
        BankAccount bankAccount =new BankAccount("Senan","123456789");
        bankAccount.deposit(200);
        bankAccount.deposit(-20);
        bankAccount.withdraw(300);
        bankAccount.withdraw(0);
        bankAccount.withdraw(50);
        System.out.println(bankAccount.showInfo());;
    }
}