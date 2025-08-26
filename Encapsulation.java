import java.util.Scanner;

class BankAccount{
    private String accountHolderName;
    private double balance;
    private String accountNumber;
       //constructor
    public  BankAccount(String accountHolderName,double balance,String accountNumber){
        this.accountHolderName=accountHolderName;
        this.balance=balance;
        this.accountNumber=accountNumber;
    }

    //getter for accountholdername
    public String getAccountHolderName(){
        return accountHolderName;

    }

    //setter
    public void setAccountHoldername(String accountHolderName){
        this.accountHolderName=accountHolderName;
    }
    //getter for accountnumber
    public String getAccountNumber(){
         return getAccountNumber();
    }
    //setter 
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Deposited: "+amount+". New Balance: "+balance);

        }else{
            System.out.println("Invalid deposit");
        }
    }

    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance-=amount;
            System.out.println("withdraw: "+amount+". Remaining Balance: "+balance);

        } else if(amount>balance){
            System.out.println("Insufficient balance!");
        }else{
            System.out.println("Invalid withdrawl amount");
        }
    }

}

public class Encapsulation {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String accountHolderName=sc.nextLine();
        String accountNumber=sc.nextLine();
        double balance=sc.nextDouble();

        BankAccount account=new BankAccount(accountHolderName,balance,accountNumber);
        System.out.println("Account Holder: "+account.getAccountHolderName());
        System.out.println("Account Number: "+account.getAccountNumber());
        System.out.println("Initial Balance: "+account.getBalance());
          

        while(true){
            int choice=sc.nextInt();
            case 1:
            

        }
    }
    
}
