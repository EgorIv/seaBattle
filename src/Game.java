public class Game {
    Player player = new Player();
    Bot bot = new Bot();
    Field playerField = new Field();
    Field botField = new Field();
    boolean turn = false;
    protected void startGame(){
        bot.placeShips(botField);
        player.placeShips(playerField);

        while (botField.hasShips() && playerField.hasShips()) {
            if (turn){
                if (!player.shot(botField.normalField, botField.shotsField, botField)){
                    turn = false;
                }
            } else {
                if (!bot.shot(playerField.normalField, playerField.shotsField, playerField)){
                    turn = true;
                }
            }
        }
    }
}
