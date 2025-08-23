package consolGame;

public class Main {
    public static void main(String[] args) {
        GameLogic gameLogic = new GameLogic();
        char choice ='y';
        while (choice == 'y') {
            choice = gameLogic.gamePlay();
        }
        System.out.println("Thanks For playing our game <3");
    }
}