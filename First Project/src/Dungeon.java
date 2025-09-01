import java.util.ArrayList;

public class Dungeon {


    int mapSizeRow;
    int mapSizeCol;
    int occupiedRow;
    int occupiedCol;
    int dungeonLvl;
    private GameController controller;
    ArrayList<ArrayList<Room>> roomMap;

    Dungeon(int sizeOverall,GameController controller,int level){
        this.setMapSizeRow(sizeOverall);
        this.setMapSizeCol(sizeOverall);

        this.createRoomMap();
        this.occupiedRow = 1;
        this.occupiedCol = 1;

        this.controller = controller;
    }
    Dungeon(int sizeRow,int sizeCol){
        this.setMapSizeRow(sizeRow);
        this.setMapSizeCol(sizeCol);
    }

    public int getMapSizeCol() {
        return mapSizeCol;
    }
    public int getMapSizeRow() {
        return mapSizeRow;
    }
    public void setMapSizeCol(int mapSizeCol) {
        this.mapSizeCol = mapSizeCol;
    }
    public void setMapSizeRow(int mapSizeRow) {
        this.mapSizeRow = mapSizeRow;
    }
    public void setRoomMap(ArrayList<ArrayList<Room>> roomMap) {
        this.roomMap = roomMap;
    }
    public void setOccupiedCol(int newCol) {
        this.occupiedCol = newCol;
    }
    public void setOccupiedRow(int newRow){
        this.occupiedRow = newRow;
    }
    public int getOccupiedCol() {return this.occupiedCol;}
    public int getOccupiedRow(){
        return this.occupiedRow;
    }

    public void createRoomMap(){
        ArrayList<ArrayList<Room>> map = new ArrayList<>(this.getMapSizeRow());

        for(var r = 0; r < this.getMapSizeRow(); r++){//rows
            ArrayList<Room> roomRow = new ArrayList<>();
            for(var c = 0; c < this.getMapSizeCol(); c++){//rows
                roomRow.add(new Room(r,c));
            }
            map.add(roomRow);
        }

        this.setRoomMap(map);
    }

    public void printRoomMap(String type){
        controller.pBreak();
        switch (type){
            case "pretty":
                for(var r = 0; r < this.roomMap.size(); r++) {//rows
                    for (var c = 0; c < this.roomMap.get(r).size(); c++) {//rows
                        this.printSingleRoom(this.roomMap.get(r).get(c));
                    }
                    System.out.println();
                }
                break;
            case "debug":
            default:
                for(var r = 0; r < this.roomMap.size(); r++) {//rows
                    for (var c = 0; c < this.roomMap.get(r).size(); c++) {//rows
                        this.roomMap.get(r).get(c).printPosition();

                    }
                }
                break;
        }
        controller.pBreak();
    }

    public void printSingleRoom(Room room){
        String roomChars = "[";

        if(room.getOccupied()){
            roomChars += " "+controller.emoji("player")+" ";
        } else if(room.isVisited()) {
            roomChars += " "+controller.emoji("visited")+" ";
        } else if(room.isImpassable()){
            roomChars += " "+controller.emoji("wall")+" ";
        } else {
            roomChars += " "+controller.emoji("unexplored")+" ";
        }

        roomChars += "]";
        System.out.print(roomChars);
    }


    public void setOccupiedRoom(int currentRow, int currentCol) {
        //unset the current
        roomMap.get(getOccupiedRow()).get(getOccupiedCol()).setOccupied(false);

        setOccupiedRow(currentRow);
        setOccupiedCol(currentCol);

        roomMap.get(getOccupiedRow()).get(getOccupiedCol()).setOccupied(true);
    }

    public Room getCurrentRoom(){
        return  roomMap.get(getOccupiedRow()).get(getOccupiedCol());
    }
}
