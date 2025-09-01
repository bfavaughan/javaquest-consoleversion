
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws InterruptedException {

        int roomSize = 5;
        int currentRow = 0;
        int currentCol = 0;

        Scanner scanner = new Scanner(System.in);

        GameController control = new GameController(scanner);

        control.printTitleScreen();
        Thread.sleep(1000);

        Hero hero = control.createOrLoadHero();

        Dungeon dungeon = new Dungeon(roomSize,control,1);

        dungeon.setOccupiedRoom(currentRow,currentCol);

        dungeon.printRoomMap("pretty");
        while(!control.gameOver){
            control.moveHero(hero, dungeon);
            control.processRoom(hero,dungeon);

            control.askToContinue();
        }


        Thread.sleep(3000);

        System.out.println("Finished Program");
        Thread.sleep(1000);
        clearScreen();
        dungeon.printRoomMap("pretty");


        scanner.close();
    }
    public static void clearScreen() {
        for (int i = 0; i < 50; ++i) {
            System.out.println();
        }
    }
}


