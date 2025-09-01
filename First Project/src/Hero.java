import java.util.ArrayList;

public class Hero {
    String name;
    int lvl;
    int exp;
    ArrayList<Equippable> equipped;

    Hero(String name){
        this.lvl = 1;
        this.exp = 0;
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getLvl() {
        return lvl;
    }

    public void setLvl(int lvl) {
        this.lvl = lvl;
    }

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }
}
