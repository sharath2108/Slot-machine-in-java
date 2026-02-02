import java.util.Random;
import java.util.Scanner;

public class java {

    public static void main(String[] args) {
        //Slot machine in java

        Scanner scanner = new Scanner(System.in);

        int balance = 100;
        int bet;
        int payout;
        String[] row;
        String PlayAgain;

        System.out.println("*********************************");
        System.out.println("Welcome to java slot machine!");
        System.out.println("*********************************");
        System.out.println("Symbols:😍 ✨ 💫 👍  ❤️");

        while(balance>0){
            System.out.println("Current balance:$"+balance);
            System.out.print("Place your Bet amount:");
            bet = scanner.nextInt();
            scanner.nextLine();


            if(bet>balance){
                System.out.println("Insufficient balance!");
                continue;
            }
            else if(bet<=0){
                System.out.println("Bet must be GreaterThen 0 ");
                continue;
            }
            else{
                balance-=bet;

            }

            System.out.println("Spinning..........");
            row=SpinRow();
            PrintRow(row);
            payout=getPayout(row,bet);

            if(payout>0){
                System.out.println("You won $:"+ payout);
                balance += payout;
            }
            else{
                System.out.println("Sorry you lost the round!");

            }
            System.out.print("Do you want to play again?(Y/N):");
            PlayAgain = scanner.nextLine().toUpperCase();

            if(!PlayAgain.equals("Y")){
                break;
            }
        }
        System.out.println("Game over! YOur Final Balance is:"+balance);
        scanner.close();



    }
    static String[] SpinRow(){
        String[] Symbols = {"😍", "✨", "💫", "👍","❤️"};
        String[] row=new String[3];
        Random random=new Random();

        for(int i=0; i<3; i++){
            row[i]=Symbols[random.nextInt(Symbols.length)];
        }
        return row;

    }
    static void PrintRow(String[] row){
        System.out.println(" "+ String.join(" | " ,row));
    }
    static int getPayout(String[] row,int bet){
       if (row[0].equals(row[1]) && row[1].equals(row[2])){
           return switch (row[0]){
            case "😍" -> bet*2;
            case "✨" -> bet*3;
            case  "💫" -> bet*4;
            case  "👍" -> bet*5;
            case "❤️" -> bet*10;
            default -> 0;
           };
       }
        if (row[0].equals(row[1])){
            return switch (row[0]){
                case "😍" -> bet*1;
                case "✨" -> bet*2;
                case  "💫" -> bet*3;
                case  "👍" -> bet*4;
                case "❤️" -> bet*5;
                default -> 0;
            };
        }
        if (row[1].equals(row[2])){
            return switch (row[1]){
                case "😍" -> bet*1;
                case "✨" -> bet*2;
                case  "💫" -> bet*3;
                case  "👍" -> bet*4;
                case "❤️" -> bet*5;
                default -> 0;
            };
        }
        return 0;





    }


}