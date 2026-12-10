import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Indito {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        int lvl = 0;
        int points = 0;
        int allMines = 12;
        int mapSize = 5;
        int money= 0;
        boolean activeAbility = false;
        Adatok f = new Adatok(lvl,points,allMines,mapSize,money,activeAbility);

        String[][] map = new String[mapSize][mapSize];

        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map.length; j++) {
                System.out.print("[" + map[i][j] + "]");
            }
            System.out.println();
        }

        int x = 5;
        int y = 1;

        ArrayList<Integer[][]> l = new ArrayList<>();













    }
}
