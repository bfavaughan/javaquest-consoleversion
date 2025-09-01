import java.util.ArrayList;
import java.util.Random;

public class Monster {
    String name;
    int lvl;
    int hp;
    int att;
    int def;
    ArrayList<Item> drops;

    Monster(){
        this.name = this.generateName();
    }

    private String generateName(){
        String[] monsterFirstNames = {
                "Snorgle",
                "Grubgut",
                "Boogernose",
                "Funglump",
                "Skidmark",
                "Toadwart",
                "Wheezy",
                "Crumpet",
                "Blibble",
                "Dumbfang",
                "Sassclaw",
                "Lumplick",
                "Picklechops",
                "Droolbert",
                "Mucus",
                "Snarkle",
                "Oozle",
                "Crusty",
                "Gobnob",
                "Vomitron"
        };
        String[] monsterLastNames = {
                "the Moist",
                "of Eternal Flatulence",
                "the Soggy",
                "of Basement Doom",
                "the Toenail Collector",
                "of Wobble Bottom",
                "the Stenchborn",
                "of Mild Inconvenience",
                "the Flatulent",
                "of Cheesebane",
                "the Crumbly",
                "of Sockrot",
                "the Pungent",
                "of Mild Regret",
                "the Terribly Average",
                "of Infinite Sneezes",
                "the Squelchy",
                "of the Forbidden Fart",
                "the Cruncher of Dreams",
                "of Ye Olde IBS"
        };

            Random rand = new Random();
            String first = monsterFirstNames[rand.nextInt(monsterFirstNames.length)];
            String last = monsterLastNames[rand.nextInt(monsterLastNames.length)];
            return first + " " + last;

    }

    private void generateStats(){

    }
}
