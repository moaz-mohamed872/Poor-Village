package consolGame;

public class GameLogic {
    private Character player;
    private Character hostile;
    private ConsolPrints printer = new ConsolPrints() ;
    private boolean playerTern = true;

    private void round(){
        int damage = 0;
        if(playerTern) {
            String choice = printer.ternOptions(player.getDamage());
            switch (choice) {
                case "1" -> damage = player.getRandomDamage();
                case "2" -> damage = player.getRandomDamage();
            }
        }
        else
            damage = hostile.getRandomDamage();

        attack(damage);
        playerTern = !playerTern;
    }

    private void attack(int damage){
        Character attacked = (playerTern)? hostile : player;
        attacked.tackDamage(damage);
        printer.printResults(playerTern, damage, hostile.getName());
        printer.printCharacterData(player, hostile);
    }

    private void startGame (){
        hostile = new Character('h');
        String choice = printer.printStartOptions(hostile);
        switch (choice){
            case "1" -> player = new Character('w');
            case "2" -> player = new Character('k');
            case "3" -> player = new Character('a');
        }

    }

    public char gamePlay(){
        startGame();
        while(player.isAlive() && hostile.isAlive()){
            round();
        }
        return printer.endOfGameMassege(player.isAlive(), hostile.getName());
    }
}
