import java.util.ArrayList;
import java.util.List;

public class PlayerBoard {
    private List<Tree> seeds;
    private List<Tree> smalls;
    private List<Tree> mediums;
    private List<Tree> bigs;
    private Species species;

    public PlayerBoard(Species species) {
        this.species = species;
        this.seeds = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            seeds.add(new Tree(0, 0, this.species));
        }
        this.smalls = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            smalls.add(new Tree(1, 0, this.species));
        }
        this.mediums = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            mediums.add(new Tree(2, 0, this.species));
        }
        this.bigs = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            bigs.add(new Tree(3, 0, this.species));
        }
    }

    public int calculateCost(int size) {
        int cost = 0;
        if (size == 0) {
            if (seeds.size() < 3) {
                cost = 2;
            } else {
                cost = 1;
            }
        } else if (size == 1) {
            if (smalls.size() < 4) {
                cost = 3;
            } else {
                cost = 2;
            }
        } else if (size == 2) {
            cost = 3;
        } else if (size == 3) {
            if (bigs.size() < 2) {
                cost = 5;
            } else {
                cost = 4;
            }
        }
        return cost;
    }
}
