import java.util.Scanner;


public class Field {
    Scanner scanner = new Scanner(System.in);
    final String[][] field = new String[10][10];
    String underline = "\u001B[4m";
    String reset = "\u001B[0m";

    protected boolean canPlaceShip(int x, int y, int direction, int length){ //проверка на возможность размещения корабля
        if (direction == 1){ // если размещение по горизонтали
            for (int q = -1; q < length+1; q++) {
                for (int l = -1; l <= 1; l++) {
                    if ((x+l) < 0 || (x+l) > 9 || (y+q) < 0 || (y+q) > 9){
                        continue;
                    }
                    if (field[x+l][y+q] == "■" || y+length > 10){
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
                    if (field[x + l][y + q] == "■" || x + length > 10) { // проверка на возможность размещения без выхода за границы карты
                        System.out.println("Нельзя разместить так корабль, введите еще раз");
                        return false;
                    }

                }
            }
            return true;
        }
        return false;
    }

    protected void placeShip(int x, int y, int direction, int length, int i){
        if (direction == 1){
            for (int g = 0; g < length; g++){
                field[x][y + g] = "■";
            }
        }
        if (direction == 2){
            for (int g = 0; g < length; g++){
                field[x + g][y] = "■";
            }
        }

    }

    protected void showField(){ //отображение поля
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
            System.out.println(reset + "");
        }
    }

    public boolean hasShips (){
        for (String[] row : field){
            for (String value: row){
                if (value == "■"){
                    return true;
                }
            }
        }
        return false;
    }
}
