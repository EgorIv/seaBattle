public class Game {
    Player player = new Player();
    Bot bot = new Bot();
    Field playerField = new Field();
    Field botField = new Field();
    boolean turn = true;
    protected void startGame(){
        bot.placeShips(botField);
        player.placeShips(playerField);
        botField.showField(botField.normalField);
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
        if (!botField.hasShips()) {
            System.out.println("Игрок победил!");
        } else {
            System.out.println("Бот победил!");
        }
    }
}
