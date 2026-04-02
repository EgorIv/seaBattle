import java.util.Objects;
import java.util.Scanner;


public class Field {
    Scanner scanner = new Scanner(System.in);
    final String[][] normalField = new String[10][10]; // поле стороны
    final String[][] shotsField = new String[10][10]; //поле противника, которое видит сторона (пустое, там отображаются выстрелы)
    public int[][] directions = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };
    String underline = "\u001B[4m";
    String reset = "\u001B[0m";

    protected boolean canPlaceShip(int x, int y, int direction, int length){ //проверка на возможность размещения корабля
        if (direction == 1){ // если размещение по горизонтали
            for (int q = -1; q < length+1; q++) {
                for (int l = -1; l <= 1; l++) {
                    if ((x+l) < 0 || (x+l) > 9 || (y+q) < 0 || (y+q) > 9){
                        continue;
                    }
                    if (normalField[x+l][y+q] == "■" || y+length > 10){
                        System.out.println("Нельзя разместить так корабль, введите еще раз");
                        return false;
                    }
                }
            }
            return true;
        }
        if (direction == 2) { // если размещение по вертикали
            for (int q = -1; q <= 1; q++) {
                for (int l = -1; l < length + 1; l++) {
                    if ((x + l) < 0 || (x + l) > 9 || (y + q) < 0 || (y + q) > 9) { // чтоб не проверял возможность размещения по несуществующим клеткам
                        continue;
                    }
                    if (normalField[x + l][y + q] == "■" || x + length > 10) { // проверка на возможность размещения без выхода за границы карты
                        System.out.println("Нельзя разместить так корабль, введите еще раз");
                        return false;
                    }

                }
            }
            return true;
        }
        return false;
    }

    protected void placeShip(int x, int y, int direction, int length, int i){ //размещение корабля
        if (direction == 1){
            for (int g = 0; g < length; g++){
                normalField[x][y + g] = "■";
            }
        }
        if (direction == 2){
            for (int g = 0; g < length; g++){
                normalField[x + g][y] = "■";
            }
        }

    }

    public void showField(String[][] field){ //отображение поля в консоли
        System.out.println(underline + "   a b c d e f g h j k ");
        for (int i = 0; i < field.length; i++) {
            if (i < 9){ // для красивого отображения, чтоб на 10 не сбивалась таблица из-за цифры
                System.out.print((i+1) + " |");
            } else {
                System.out.print((i+1) + "|");
            }
            for (int j = 0; j < field[i].length; j++) {
                if (field[i][j] == null){
                    System.out.print(underline + " |");
                } else {
                    System.out.print(underline + field[i][j] + "|");
                }
            }
            System.out.println(reset);
        }
    }

    public boolean hasShips (){ //проверка на наличие корабля в данной клетке
        for (String[] row : normalField){
            for (String value: row){
                if (Objects.equals(value, "■")){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isShipAlive(String[][] enemyField, int x, int y){ //проверка на наличие рядом целых палуб (при попадании по кораблю, для закраски полей вокруг в случае уничтожения)

        for (int[] d :directions) {
            if (x + d[0] < 0 || y + d[1] < 0 || x + d[0] > 9 || y + d[1] > 9){
                continue;
            }
            if ("■".equals(enemyField[x + d[0]][y + d[1]])){
                return true;
            }
        }
        return false;
    }
    private boolean isInside(String[][] field, int x, int y) {
        return x >= 0 && y >= 0 && x < field.length && y < field[0].length;
    }
    public void fillingAroundDestroyedShip(Field field, String[][] enemyField, int x, int y){
        boolean horizontal = false;
        boolean vertical = false;

        if (isInside(enemyField, x, y - 1) && "X".equals(enemyField[x][y - 1])) { // проверяем вправо/влево
            horizontal = true;
        }
        if (isInside(enemyField, x, y + 1) && "X".equals(enemyField[x][y + 1])) {
            horizontal = true;
        }

        if (isInside(enemyField, x - 1, y) && "X".equals(enemyField[x - 1][y])) { // проверяем вверх/вниз
            vertical = true;
        }
        if (isInside(enemyField, x + 1, y) && "X".equals(enemyField[x + 1][y])) {
            vertical = true;
        }

        int left = y;
        int right = y;
        while (isInside(enemyField, x, left - 1) && "X".equals(enemyField[x][left - 1])) { // идем влево
            left--;
        }
        while (isInside(enemyField, x, right + 1) && "X".equals(enemyField[x][right + 1])) { // идем вправо
            right++;
        }

        int top = x;
        int bottom = x;
        while (isInside(enemyField, top - 1, y) && "X".equals(enemyField[top - 1][y])) { // идем вверх
            top--;
        }
        while (isInside(enemyField, bottom + 1, y) && "X".equals(enemyField[bottom + 1][y])) { // вниз
            bottom++;
        }
        if (horizontal == true){
            for (int i = left; i <= right; i++) {
                fillAround(enemyField, x, i);
            }
        } else if (vertical == true){
            for (int i = top; i <= bottom; i++) {
                fillAround(enemyField, i, y);
            }
        } else {
            fillAround(enemyField, x, y);
        }
    }
    private void fillAround(String[][] field, int x, int y) {
        for (int r = -1; r <= 1; r++) {
            for (int p = -1; p <= 1; p++) {
                int nx = x + r;
                int ny = y + p;

                if (isInside(field, nx, ny) && field[nx][ny] == null) {
                    field[nx][ny] = "o";
                }
            }
        }
    }
}
