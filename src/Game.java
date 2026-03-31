public class Game {
    Player player = new Player();
    Bot bot = new Bot();
    Field playerField = new Field();
    Field botField = new Field();
    boolean turn = true;
    protected void startGame(){
        bot.placeShips(botField);
        player.placeShips(playerField);

        while (botField.hasShips() && playerField.hasShips()) {
            if (turn){
                player.shot(botField.field);
            } else {
                bot.shot(playerField.field);
            }
        }
    }
}
