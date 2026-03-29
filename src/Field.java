import java.util.Scanner;


public class Field {
    static Scanner scanner = new Scanner(System.in);
    static final char[][] playerField = new char[10][10];
    static String underline = "\u001B[4m";
    static String reset = "\u001B[0m";
    protected static void fillField(){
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
                if (direction == 1){
                    for (int q = -1; q < shipType[i][1]+1; q++) {
                        for (int l = -1; l <= 1; l++) {
                            if (playerField[x+l][y+q] == 1){
                                System.out.println("Неверное расположение корабля, попробуйте снова");
                                break;
                            }
                        }
                    }
                    for (int k = 0; k < shipType[i][1]; k++){
                        playerField[x][y + k] = 1;
                    }
                }
                if (direction == 2){
                    for (int k = 0; k < shipType[i][1]; k++){
                        playerField[x + k][y] = 1;
                    }
                }
            showField();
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
