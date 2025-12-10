import java.util.ArrayList;
import java.util.List;

public class Player {
    private final Species species;
    private int solarPoints;
    private int leafPoints;
    private List<Tree> availableTrees;

    public Player(Species species) {
        this.species = species;
        this.solarPoints = 0;
        this.leafPoints = 0;
        this.availableTrees = makeStarterTrees();
    }

    public List<Tree> makeStarterTrees() {
        List<Tree> starterTrees = new ArrayList<>();
        starterTrees.add(new Tree(0, 0, this.species));
        starterTrees.add(new Tree(0, 0, this.species));
        for (int i = 0; i < 4; i++) {
            starterTrees.add(new Tree(1, 0, this.species));
        }
        return starterTrees;
    }
    
    public void gainSolarPoints(int points) {
        this.solarPoints += points;
    }

    public void spendSolarPoints(int points) {
        this.solarPoints -= points;
    }

    public void gainLeafPoints(int points) {
        this.leafPoints += points;
    }
}
