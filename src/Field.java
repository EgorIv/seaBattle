import java.util.Scanner;


public class Field {
    static Scanner scanner = new Scanner(System.in);
    static final char[][] playerField = new char[10][10];
    static String underline = "\u001B[4m";
    static String reset = "\u001B[0m";
    protected void fillField(){
        int x; //создаем переменные под координаты корабля
        int y;
        int direction;
        int[][] shipType = {{1, 4}, {2, 3}, {3, 2}, {4, 1}}; //двумерный массив, где первое значение - количество кораблей, а второе - количество палуб на данных кораблях
        for (int i = 0; i < 4; i++){ //цикл прохода по двумерному массиву на каждую комбинацию количества кораблей + количества палуб
            for (int j = 0; j < shipType[i][0]; j++) { // проход по количеству кораблей
                System.out.println("Введите координаты " + shipType[i][1] + "-палубного корабля");
                System.out.println("Введите координаты по горизонтали: ");
                x = scanner.nextInt() - 1;
                System.out.println("Введите координаты по вертикали: ");
                y = scanner.nextInt() - 1;

                if (shipType[i][1] == 1){ // Если корабль 1-палубный, то выбор направления не нужен
                    playerField[x][y] = 1;
                }

                System.out.println("Введите направление: 1 - расположить корабль по горизонтали, 2 - по вертикали");
                direction = scanner.nextInt();

                if (canPlaceShip(x, y, direction, shipType[i][1])){
                    placeShip(x, y, direction, shipType[i][1], i);
                } else {
                    j--;
                }
            showField();
            }
        }
    }

    private static boolean canPlaceShip(int x, int y, int direction, int length){ //проверка на возможность размещения корабля
        if (direction == 1){ // если размещение по горизонтали
            for (int q = -1; q < length+1; q++) {
                for (int l = -1; l <= 1; l++) {
                    if ((x+l) < 0 || (x+l) > 9 || (y+q) < 0 || (y+q) > 9){
                        continue;
                    }
                    if (playerField[x+l][y+q] == 1 || y+length > 10){
                        System.out.println("Нельзя разместить так корабль, введите еще раз");
                        return false;
                    }
                }
            }
            return true;
        }
        if (direction == 2){ // если размещение по вертикали
            for (int q = -1; q <= 1; q++) {
                for (int l = -1; l < length+1; l++) {
                    if ((x+l) < 0 || (x+l) > 9 || (y+q) < 0 || (y+q) > 9){ // чтоб не проверял возможность размещения по несуществующим клеткам
                        continue;
                    }
                    if (playerField[x+l][y+q] == 1 || x+length > 10){ // проверка на возможность размещения без выхода за границы карты
                        System.out.println("Нельзя разместить так корабль, введите еще раз");
                        return false;
                    }

                }
            }
            return true;
        }
        return false;
    }

    private static void placeShip(int x, int y, int direction, int length, int i){
        if (direction == 1){
            for (int g = 0; g < length; g++){
                playerField[x][y + g] = 1;
            }
        }
        if (direction == 2){
            for (int g = 0; g < length; g++){
                playerField[x + g][y] = 1;
            }
        }

    }

    public static void showField(){ //отображение поля
        System.out.println(underline + "   a b c d e f g h j k ");
        for (int i = 0; i < playerField.length; i++) {
            if (i < 9){ // для красивого отображения, чтоб на 10 не сбивалась таблица из-за цифры
                System.out.print((i+1) + " |");
            } else {
                System.out.print((i+1) + "|");
            }
            for (int j = 0; j < playerField[i].length; j++) {
                if (playerField[i][j] == 0){
                    System.out.print(underline + " |");
                } else {
                    System.out.print(underline + playerField[i][j] + "|");
                }
            }
            System.out.println(reset + "");
        }
    }
}
