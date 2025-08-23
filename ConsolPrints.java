package consolGame;

import java.util.Scanner;

public class ConsolPrints {

    private Scanner scanner = new Scanner(System.in);

    public void printCharacterData(Character player, Character hostile){
        System.out.print("Your Health : " + player.getHealth()+" | ");
        System.out.print(hostile.getName() + "Health : " + hostile.getHealth());
        System.out.println();
        System.out.println();
    }

    public String printStartOptions(Character hostile){
        System.out.println("\n\n\t\t!!\tWellcome To our Poor Village\t!!");
        System.out.println("Watch out !! a " + hostile.getName() + " is approaching");
        System.out.print(hostile.getName() + " has " + hostile.getHealth() +" HP, ");
        System.out.println("and can do up to " + hostile.getDamage() + " points of damage");
        while (true) {
            System.out.println("Choose a character to fight the " + hostile.getName() + " :");
            System.out.println("1) Wizzard : 30 Damage | 60 Health");
            System.out.println("2) Knite : 20 Damage | 100 Health");
            System.out.println("3) Archer : 15 Damage | 120 Health");
            System.out.println("Note : every character has a special attack that can get up to 20 points of damage");
            System.out.println("BUT , it can easily miss because it is so powerful, so it gives a random point of damage, varreis from 0 to damage + 20");
            String choice = scanner.next();
            if (choice.equals("1") || choice.equals("2") || choice.equals("3"))
                return choice;
            System.out.println("invalid input ...\t try again\n");
        }
    }

    public String ternOptions(int playerDamage){
        while (true){
            System.out.println("Choose your Attack");
            System.out.println("1) Normal attack (" + playerDamage + ")");
            System.out.println("2) Special Attack(0 -> " + (playerDamage+20) + ")");
            String choice = scanner.next();
            if (choice.equals("1") || choice.equals("2"))
                return choice;
            System.out.println("invalid input ...\t try again\n");
        }
    }

    public void printResults(boolean playerTern, int takenDamage, String hostile){
        if(playerTern){
            System.out.println("The " + hostile + " took " + takenDamage + " damage points, Great attack !!");
        }
        else {
            System.out.println("You took " + takenDamage + " damage points, Watch out !!");
        }
    }

    public char endOfGameMassege(boolean playerWon, String hostile){
        if (playerWon)
            System.out.println("YOU WON, you saved our lovely village !!");
        else {
            System.out.println("THE" + hostile.toUpperCase() + " WON, our village is doomed !!");
            System.out.println("Thanks for trying to help us");
        }
        while(true) {
            System.out.print("Do you want to Play again ? (y = yes | n = no)  :");
            String choice = scanner.next();
            switch (choice.toLowerCase()) {
                case "y" -> {
                    return 'y';
                }
                case "n" -> {
                    return 'n';
                }
                default -> {
                    System.out.println("Invalid answer ...\t try again");
                }
            }
        }
    }
}
