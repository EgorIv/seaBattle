import java.util.Random;
import java.util.Scanner;

public class Player {
    Scanner scanner = new Scanner(System.in);
    protected static final int[][] SHIP_TYPES = {{1, 4}, {2, 3}, {3, 2}, {4, 1}}; //двумерный массив, где первое значение - количество кораблей, а второе - количество палуб на данных кораблях
    Random random = new Random();
    public void placeShips(Field field){
        int x; //создаем переменные под координаты корабля
        int y;
        int direction;
//        for (int i = 0; i < SHIP_TYPES.length; i++){ //цикл прохода по двумерному массиву на каждую комбинацию количества кораблей + количества палуб
//            for (int j = 0; j < SHIP_TYPES[i][0]; j++) { // проход по количеству кораблей
//                System.out.println("Введите координаты " + SHIP_TYPES[i][1] + "-палубного корабля");
//                System.out.println("Введите координаты по вертикали: ");
//                x = scanner.nextInt() - 1;
//                System.out.println("Введите координаты по горизонтали: ");
//                y = scanner.nextInt() - 1;
//
//                System.out.println("Введите направление: 1 - расположить корабль по горизонтали, 2 - по вертикали");
//                direction = scanner.nextInt();
//
//                if (field.canPlaceShip(x, y, direction, SHIP_TYPES[i][1])){
//                    field.placeShip(x, y, direction, SHIP_TYPES[i][1], i);
//                } else {
//                    j--;
//                    continue;
//                }
//                field.showField(field);
//            }
//        }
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
            field.showField(field.normalField);

        }
    }

    public boolean shot (String[][] enemyField, String[][] shotField, Field field){
        int x; //создаем переменные под координаты выстрела
        int y;
        System.out.println("Введите координаты по горизонтали: ");
        x = scanner.nextInt() - 1;
        System.out.println("Введите координаты по вертикали: ");
        y = scanner.nextInt() - 1;
        if (x < 0 || y < 0 || x > 9 || y > 9){
            System.out.println("Неправильно введены координаты");
            return true;
        }
        if (enemyField[x][y] == null){
            enemyField[x][y] = "o";
            shotField[x][y] = "o";

            System.out.println("Поле противника:");
            field.showField(shotField);
            return false;
        } else if ("■".equals(enemyField[x][y])) {
            enemyField[x][y] = "X";
            shotField[x][y] = "X";
            if (!field.isShipAlive(enemyField, x, y)){
                field.fillingAroundDestroyedShip(field, shotField, x, y);
            }
            System.out.println("Поле противника:");
            field.showField(shotField);
            return true;
        } else {
            System.out.println("Сюда уже был произведен выстрел");
            return true;
        }
    }
}
