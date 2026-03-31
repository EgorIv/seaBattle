import java.util.Scanner;

public class Player {
    Scanner scanner = new Scanner(System.in);
    protected static final int[][] SHIP_TYPES = {{1, 4}, {2, 3}, {3, 2}, {4, 1}}; //двумерный массив, где первое значение - количество кораблей, а второе - количество палуб на данных кораблях

    public void placeShips(Field field){
        int x; //создаем переменные под координаты корабля
        int y;
        int direction;
        for (int i = 0; i < SHIP_TYPES.length; i++){ //цикл прохода по двумерному массиву на каждую комбинацию количества кораблей + количества палуб
            for (int j = 0; j < SHIP_TYPES[i][0]; j++) { // проход по количеству кораблей
                System.out.println("Введите координаты " + SHIP_TYPES[i][1] + "-палубного корабля");
                System.out.println("Введите координаты по вертикали: ");
                x = scanner.nextInt() - 1;
                System.out.println("Введите координаты по горизонтали: ");
                y = scanner.nextInt() - 1;

                System.out.println("Введите направление: 1 - расположить корабль по горизонтали, 2 - по вертикали");
                direction = scanner.nextInt();

                if (field.canPlaceShip(x, y, direction, SHIP_TYPES[i][1])){
                    field.placeShip(x, y, direction, SHIP_TYPES[i][1], i);
                } else {
                    j--;
                    continue;
                }
                field.showField();
            }
        }
    }

    public boolean shot (String[][] enemyField){
        int x; //создаем переменные под координаты выстрела
        int y;
        System.out.println("Введите координаты по горизонтали: ");
        x = scanner.nextInt() - 1;
        System.out.println("Введите координаты по вертикали: ");
        y = scanner.nextInt() - 1;
        if (enemyField[x][y] == null){
            enemyField[x][y] = "o";
        } else if (enemyField[x][y] == "■") {
            enemyField[x][y] = "X";
        } else {
            return false;
        }
        return true;
    }
}
