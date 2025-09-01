import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class GameController {

    String gameStatus;
    boolean gameOver;
    Scanner scanner;
    private final Map<String, String> colorMap = new HashMap<>();
    private final Map<String, String> emojiMap = new HashMap<>();

    GameController(Scanner scanner){
        this.scanner = scanner;
        this.gameOver = false;
        this.setColorMap();
        this.setEmojiMap();
        this.setGameStatus("start");
    }

    private void setColorMap(){
        this.colorMap.put("reset", "\u001B[0m");
        this.colorMap.put("red", "\u001B[31m");
        this.colorMap.put("green", "\u001B[32m");
        this.colorMap.put("yellow", "\u001B[33m");
        this.colorMap.put("blue", "\u001B[34m");
        this.colorMap.put("purple", "\u001B[35m");
        this.colorMap.put("cyan", "\u001B[36m");
        this.colorMap.put("white", "\u001B[37m");
        this.colorMap.put("bold", "\u001B[1m");
        this.colorMap.put("dim", "\u001B[2m");
        this.colorMap.put("underline", "\u001B[4m");
    }
    private void setEmojiMap(){
        emojiMap.put("player", "😎");
        emojiMap.put("unexplored", "❔");
        emojiMap.put("visited", "✔️");
        emojiMap.put("wall", "❌");
        emojiMap.put("monster", "👹");
        emojiMap.put("item", "💰");
    }
    public String c(String color, String text) {
        return color(color) + text + color("reset");
    }
    public String color(String name) {
        return colorMap.getOrDefault(name.toLowerCase(), "");
    }
    public String emoji(String key) {
        return emojiMap.getOrDefault(key.toLowerCase(), "?");
    }

    public String getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(String gameStatus) {
        this.gameStatus = gameStatus;
    }

    public void printTitleScreen() throws InterruptedException {
        System.out.println( """
                
                     ██  █████  ██    ██  █████   ██████  ██    ██ ███████ ███████ ████████\s
                     ██ ██   ██ ██    ██ ██   ██ ██    ██ ██    ██ ██      ██         ██   \s
                     ██ ███████ ██    ██ ███████ ██    ██ ██    ██ █████   ███████    ██   \s
                ██   ██ ██   ██  ██  ██  ██   ██ ██ ▄▄ ██ ██    ██ ██           ██    ██   \s
                 █████  ██   ██   ████   ██   ██  ██████   ██████  ███████ ███████    ██   \s
                                                     ▀▀                                    \s
                """);

        Thread.sleep(500);
        System.out.println( """
                                        Curse of the Sacred Syntax
                                        ----**** Ben A-V ****-----
                """);

        Thread.sleep(500);
        printTextBlock("Symbol Legend:",emojiMap);
    }

    public void moveHero(Hero hero, Dungeon dungeon){
        System.out.println("How do you want to move? W A S D");
        boolean movementCorrect = false;
        char move = '?';
        while (!movementCorrect){
            try{
                String movement = this.scanner.nextLine().toUpperCase();

                if(movement.length() != 1){
                    System.out.println("Please type in only a single character WASD");
                } else {
                    switch (movement) {
                        case "W":
                        case "S":
                        case "D":
                        case "A":
                            movementCorrect = processMove(movement.charAt(0),hero,dungeon);
                            break;
                        default:
                            System.out.println("I don't recognise that charater! This not right -- "+movement);
                            break;
                    }

                }

            } catch (InputMismatchException e){
                System.out.printf("Please type in a string!");
            }
        }

        dungeon.printRoomMap("pretty");
    }
    private boolean processMove(char move, Hero hero, Dungeon dungeon){
        var haveWeMoved = false;
        int attemptOccupy_row = dungeon.getOccupiedRow();
        int attemptOccupy_col = dungeon.getOccupiedCol();

        System.out.println("CURRENT Row: "+attemptOccupy_row+" Col:"+attemptOccupy_col+".");

        switch (move){
            case 'W':
                attemptOccupy_row--;
                break;
            case 'S':
                attemptOccupy_row++;
                break;
            case 'D':
                attemptOccupy_col++;
                break;
            case 'A':
                attemptOccupy_col--;
                break;
        }

        System.out.println("AFTER Row: "+attemptOccupy_row+" Col:"+attemptOccupy_col+".");

        //check if out of bounds



        if(     attemptOccupy_row < 0 ||
                attemptOccupy_row > dungeon.getMapSizeRow() ||
                attemptOccupy_col < 0 ||
                attemptOccupy_col > dungeon.getMapSizeCol()
        ){
            System.out.println("You cannot, move here, you would go out of bounds of the map!");
        } else {
            dungeon.setOccupiedRoom(attemptOccupy_row,attemptOccupy_col);
            haveWeMoved = true;

            System.out.println("Great, you've moved to room Row: "+dungeon.getOccupiedRow()+" Col:"+dungeon.getOccupiedCol()+". I wonder what's waiting there!");
        }


        return haveWeMoved;
    }

    public Hero createOrLoadHero() {

        System.out.printf("Please enter your Hero's Name to continue");
        System.out.println();
        String name = this.scanner.nextLine();
        Hero hero = new Hero(name);

        System.out.printf("Welcome to JavaQuest, our hero "+name+". Jumanji needs you.");
        return hero;
    }
    public void pBreak(){
        System.out.println();
        System.out.println("*---------------------------------------*");
        System.out.println();
    }

    public void askToContinue() {
        while (true) {
            System.out.println();
            Map<String, String> options = Map.of(
                    "", "Continue",
                    "S", "Save Game",
                    "SQ", "Save & Quit",
                    "Q", "Quit without saving"
            );

            printTextBlock("Would you like to keep going?", options);
            System.out.print("→ Your choice: ");

            String input = scanner.nextLine().trim().toUpperCase();

            switch (input) {
                case "":
                    System.out.println("You chose... to press on. The dungeon watches silently.");
                    return;

                case "S":
                    System.out.println("Saving your progress... the dungeon remembers.");
                    this.saveGame();
                    return;

                case "SQ":
                    System.out.println("Saving... and retreating into the shadows.");
                    this.saveGame();
                    this.gameOver = true;
                    break;

                case "Q":
                    System.out.println("You turn your back to the dungeon... for now.");
                    this.gameOver = true;
                    break;

                default:
                    System.out.println("The dungeon does not understand your feeble words. Try again.");
                    continue;
            }

            break; // break the loop if a valid quit/save&quit option is selected
        }

        if (this.gameOver) {
            System.out.println();
            System.out.println("💀 The dungeon whispers as you leave...");
            System.out.println("\"Y̶o̶u̶ ̶m̶a̶y̶ ̶r̶e̶s̶t̶,̶ ̶a̶d̶v̶e̶n̶t̶u̶r̶e̶r̶...̶ ̶b̶u̶t̶ ̶i̶t̶ ̶w̶i̶l̶l̶ ̶w̶a̶i̶t̶.̶\"");
            System.out.println("💀 Thanks for playing.");
        }
    }

    public void saveGame() {
        // Dummy save function
        System.out.println("[Game saved.]");
    }

    public boolean isGameOver() {
        return this.gameOver;
    }
    public void printTextBlock(String title, Map<String, String> options) {
        // Determine the maximum width of the block
        int maxWidth = title.length();
        for (Map.Entry<String, String> entry : options.entrySet()) {
            String line = "  [" + entry.getKey() + "] → " + entry.getValue();
            maxWidth = Math.max(maxWidth, line.length());
        }
        maxWidth += 4; // Padding for borders

        // Print top border
        System.out.println("╔" + "═".repeat(maxWidth) + "╗");

        // Print title
        String titleLine = "║ " + title;
        titleLine += " ".repeat(maxWidth - title.length() - 1) + "║";
        System.out.println(titleLine);

        // Print divider
        System.out.println("║" + "─".repeat(maxWidth) + "║");

        // Print options
        for (Map.Entry<String, String> entry : options.entrySet()) {
            String line = "  [" + entry.getKey() + "] → " + entry.getValue();
            String optionLine = "║ " + line;
            optionLine += " ".repeat(maxWidth - line.length() - 1) + "║";
            System.out.println(optionLine);
        }

        // Print bottom border
        System.out.println("╚" + "═".repeat(maxWidth) + "╝");
    }
    public void processRoom(Hero hero, Dungeon dungeon){

    }
}

