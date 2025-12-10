public class Tree {
    private Stage stage;
    private final int position;
    private boolean isReceivingSun;
    private final Species species;

    public Tree(Stage stage, int position, Species species) {
        this.stage = stage;
        this.position = position;
        this.species = species;
        this.isReceivingSun = true;
    }
}
