import java.util.Random;

public class Bot extends Player {
    private Random random = new Random();
    @Override
    public void placeShips(Field field){

        int x; //создаем переменные под координаты корабля
        int y;
        int direction;
        for (int i = 0; i < SHIP_TYPES.length; i++){ //цикл прохода по двумерному массиву на каждую комбинацию количества кораблей + количества палуб
            for (int j = 0; j < SHIP_TYPES[i][0]; j++) { // проход по количеству кораблей
                boolean placed = false;
                while (!placed){
                    x = random.nextInt(10);
                    y = random.nextInt(10);
                    direction = random.nextInt(2) + 1;

                    if (field.canPlaceShip(x, y, direction, SHIP_TYPES[i][1])){
                        field.placeShip(x, y, direction, SHIP_TYPES[i][1], i);
                        placed = true;
                    }
                }
            }
        }
        field.showField();

    }
}
