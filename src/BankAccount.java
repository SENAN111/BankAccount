public class BankAccount {
    private String ownerName;
    private final String accountNumber;
    private double balance;

    public BankAccount(String ownerName, String accountNumber) {
        setOwnerName(ownerName);
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            System.out.println("Ad bos ola bilmez");
        } else {
            this.ownerName = ownerName;
        }
    }


    public String getAccountNumber() {
        return accountNumber;
    }


    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Mebleg 0 ve ya menfi ola bilmez!");

        }
        else
        {
            this.balance+=amount;
            System.out.println( "Emeliyyat ugurlu oldu balansiniz: "+balance);
        }
    }
    public  void  withdraw(double amount)
    {
        if(amount<=0)
        {
            System.out.println("Mebleg menfi ve ya 0 ola bilmez");
        }
        else if (amount>balance)
        {
            System.out.println("Balansda kifayet qeder mebleg yoxdur");
        }
        else {
            balance-=amount;
            System.out.println("Emeliyyat ugurlu oldu balansiniz: "+balance);
        }

    }


    public String showInfo() {
        return "BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                '}';
    }
}
