
import java.util.Scanner;

class ATM
{
    float Balance;
    int  PIN=2312;

    public void checkpin(){

        System.out.println("Enter Your PIN: ");

        Scanner sc = new Scanner(System.in);
        int enteredpin = sc.nextInt();
        if (enteredpin ==PIN){
            menu();
        }
        else {
            System.out.println("Enter the valid PIN");
        }
    }

    public void menu(){

        System.out.println("");
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. EXIT");
        System.out.println("");
        System.out.print("Enter your Choise: ");

        Scanner sc = new Scanner(System.in);
        int opt = sc.nextInt();

        if( opt == 1){
            checkBalence();
        }
        else if( opt == 2){
            withdrawMoney();
        }
        else if (opt==3) {
            depositMoney();
        }
        else if (opt==4) {
            return;
        }
        else {
            System.out.println("Enter the valid choise");
        }


    }

    public void checkBalence(){

        System.out.print("Banlance: "+Balance);
        System.out.println("");
        menu();
    }
    public void withdrawMoney(){
        System.out.print("Enter Amount to Withdraw: ");
        Scanner sc= new Scanner(System.in);
        float amount = sc.nextInt();
        if (amount>Balance){
            System.out.println("");
            System.out.println("Insufficent Banlane ");
        }
        else if (amount<0)
        {
            System.out.println("");
            System.out.println("Amount Error ");

        }
        else{
            Balance=Balance-amount;
            System.out.println("");
            System.out.println("Money Withdraw Successful");
        }
        menu();
    }
    public void depositMoney(){
        System.out.println("");
        System.out.print("Enter the Deposit Amount: ");
        Scanner sc= new Scanner(System.in);
        float amount =sc.nextInt();

        if (amount>0)
        {
            Balance=Balance+amount;
            System.out.println("");
            System.out.println("Money Deposit Successfully");

        }
        else if(amount<0)
        {
            System.out.println("");
            System.out.println("Amount Error ");
        }


        menu();

    }

}

public class ATMMachine {
    public static void main(String[] args){
        ATM obj = new ATM();
        obj.checkpin();

    }
}
