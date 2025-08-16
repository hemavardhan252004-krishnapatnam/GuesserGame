import java.util.*;
class Guesser{
    int guessNum;
    int guessNum(){
        Scanner sc=new Scanner(System.in);
        do{
            System.out.println("Guesser kindly guess number");
            guessNum=sc.nextInt();
            if(guessNum>=11){

                System.out.println("The number should be in the range of 0 to 9");
            }
            
        }while( guessNum>=11);
        
        
        return guessNum;
    }
    
}
class player1{
    int guessNum;
    int guessNum(){
        Scanner sc=new Scanner(System.in);
        do{
            System.out.println("Player 1 kindly guess number");
            guessNum=sc.nextInt();
            if(guessNum>=11){

                System.out.println("The number should be in the range of 0 to 9");
            }
            
        }while( guessNum>=11);
        return guessNum;
    }
}
class player2{
    int guessNum;
    int guessNum(){
        Scanner sc=new Scanner(System.in);
        do{
            System.out.println("Player 2 kindly guess number");
            guessNum=sc.nextInt();
            if(guessNum>=11){

                System.out.println("The number should be in the range of 0 to 9");
            }
            
        }while( guessNum>=11);
        return guessNum;
    }
}
class player3{
    int guessNum;
    int guessNum(){
        Scanner sc=new Scanner(System.in);
        do{
            System.out.println("Player 3 kindly guess number");
            guessNum=sc.nextInt();
            if(guessNum>=11){

                System.out.println("The number should be in the range of 0 to 9");
            }
            
        }while( guessNum>=11);
        return guessNum;
    }
}
class umpire{
    int numFromGuesser;
    int numFromPlayer1;
    int numFromPlayer2;
    int numFromPlayer3;
    void collectNumFromGuesser(){
        Guesser obj=new Guesser();
        numFromGuesser=obj.guessNum();
    }
    void collectNumFromPlayers(){
        player1 p1=new player1();
        numFromPlayer1=p1.guessNum();
        player2 p2=new player2();
        numFromPlayer2=p2.guessNum();
        player3 p3=new player3();
        numFromPlayer3=p3.guessNum();

    }
    int compare(){
        int correctCount = 0;

        if (numFromGuesser == numFromPlayer1) correctCount++;
        if (numFromGuesser == numFromPlayer2) correctCount++;
        if (numFromGuesser == numFromPlayer3) correctCount++;
        if(numFromGuesser==numFromPlayer1){
            if(numFromGuesser==numFromPlayer2&&numFromGuesser==numFromPlayer3){
                System.out.println("all the 3 players had guessed the number correctly");
                
            }else if(numFromGuesser==numFromPlayer2){
                System.out.println("The player 1 and Player 2 guessed the number correctly , Player 3 Lost the game better luck next time!...");
                
            }else if(numFromGuesser==numFromPlayer3){
                System.out.println("The player 1 and Player 3 guessed the number correctly , Player 2 Lost the game better luck next time!..");
            }else{
                System.out.println("Player 1 is the Winner");
            }
            
        }
        else if(numFromGuesser==numFromPlayer2){
            
            if(numFromGuesser==numFromPlayer3){
                System.out.println("The player 2 and Player 3 guessed the number correctly , Player 1 Lost the game better luck next time!.");
            }else{
                System.out.println("Player 2 won the game");
            }
            
        }else if(numFromGuesser==numFromPlayer3){
            System.out.println("Player 3 won the game");
        }else{
            System.out.println("No one guess the number Better luck next Time!....");
        }

        if(correctCount>1){
            System.out.println("Game is going to happen again");
        }
        return 2;
    }
    
}
public class GuessingAnumber {
    public static void main(String[] args) {
        umpire u=new umpire();
        u.collectNumFromGuesser();
        u.collectNumFromPlayers();
        u.compare();
    }
    
}