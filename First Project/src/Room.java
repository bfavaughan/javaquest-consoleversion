public class Room {
    int positionRow;
    int positionCol;
    boolean occupied;
    boolean visited;
    boolean impassable;
    boolean hasChest;
    boolean hasMonster;
    Monster occupiedMonster;
    Item chestContent;

    Room(int posRow,int posCol){
        this.setPositionRow(posRow);
        this.setPositionCol(posCol);
    }

    public boolean getOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public int getPositionRow() {
        return positionRow;
    }

    public int getPositionCol() {
        return positionCol;
    }

    public void setPositionRow(int positionRow) {
        this.positionRow = positionRow;
    }

    public void setPositionCol(int positionCol) {
        this.positionCol = positionCol;
    }
    
    public void printPosition(){
        System.out.println("This room is at ROW: "+this.positionRow+" COL: "+this.positionCol);
    }
    public void setVisited() {
        this.visited = true;
    }
    public boolean isVisited() {

        return this.visited;
    }
    public void setImpassable() {
        this.impassable = true;
    }
    public boolean isImpassable() {
        return this.impassable;
    }

    public void generateRoomStuff() {

        System.out.println("You enter the room and all is silent so far");
        //what can you do in the room?
        String[] thingsToDo = ["Nothing","Monster","Chest"];

        String selectedThing =
    }
}
