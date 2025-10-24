    import java.util.Scanner;
    public class ATM {
        public static void main(String[] args)
        {
            Scanner ATM = new Scanner(System.in);
            System.out.println("**** ATM MINI PROJECT ****");
            boolean login = false;//intiallly user is not login . its data type to show wether true or false
            for(int i = 1 ; i<=3 ; i++)
            {
                //System.out.println("You have 3 attempt to Enter your Pin so be sure about your PIN ");
                System.out.println("Enter Pin ATM Number Only 5 Digits :");
                int pin = ATM.nextInt();
                if(pin==66667){
                    System.out.println("PIN VALID : Login Successful ");
                    login = true;//now if we enter correct then True or yes , otherwise false
                    break;
                } else {
                    System.out.println("PIN INVALID");
                    System.out.println("YOU HAVE LEFT :" + (3 - i) + " : Attempt");
                }
            }
            if(!login){
                System.out.println("PIN InVALID : Account is not yours :( ");
            } else {
                System.out.println("Welcome to your BANK ACCOUNT !!! ");
            }
            int balance =  0 ;
            while(true)
            {

                char option = ATM.next().charAt(0);
    //next() reads a single token (like "A").
    //Then .charAt(0) grabs the first character.
                System.out.println("\nEnter an alphabet under ( A,B,C,D, ) For your need");
                System.out.println(" 'A' : DEPOSIT :");
                System.out.println(" 'B' : WITHDRAW :");
                System.out.println(" 'C' : CHECK BALANCE :");
                System.out.println(" 'D' : Exit");
                switch(option)
                {
                    case 'A':
                    {
                        System.out.println("Enter amount to Deposit :");
                        int DepositAmount = ATM.nextInt();
                        balance = Deposit(balance , DepositAmount);

                        break ;
                    }
                    case 'B':
                    {
                        System.out.println("Enter amount to Withdraw :");
                        int WithdrawAmount = ATM.nextInt();
                        balance = Withdraw(balance , WithdrawAmount);
                        break ;
                    }
                    case 'C':
                    {
                        check_balance(balance);
                        break;
                    }
                    case 'D':
                    {
                        System.out.println("Exiting Account :");
                        return;

                    }
                    default:
                    {
                        System.out.println("Invalid Option :( ");
                        break;

                    }
                }


            }
        }

        public static int Deposit(int balance , int amount)
        {
            if(amount > 0)
            {

                balance = balance + amount;
                System.out.println("Deposited Amount :" + balance );
            } else
            {
                System.out.println("Invalid Amount :( ");
            }
            return balance;
        }
        public static int Withdraw(int balance , int amount)
        {
            if(amount > 0 &&  amount <= balance)
            {
                balance = balance - amount;
                System.out.println("Withdrawal Amount :" + balance );
            }else
            {
                System.out.println("Invalid Amount :( ");
            }
            return balance;
        }
        public static void check_balance(int balance)
        {
            System.out.println(" Your current Balance :" + balance);
        }


    }