public class Space {
    private final int leafValue;
    private final int name;
    private boolean isEmpty;
    private Tree tree;
    private Space firstSpace;
    private Space secondSpace;
    private Space thirdSpace;
    private Space fourthSpace;
    private Space fifthSpace;
    private Space sixthSpace;

    public Space(int leafValue, int name) {
        this.leafValue = leafValue;
        this.isEmpty = true;
        this.name = name;
        this.tree = null;
    }

    public void setIsEmpty(boolean isEmpty) {
        this.isEmpty = isEmpty;
    }

    public void setTree(Tree tree) {
        if (isEmpty) {
            this.tree = tree;
        } else {
            System.out.println("This space is already occupied");
        }
    }

    public void setFirstSpace(Space space) {
        this.firstSpace = space;
    }

    public void setSecondSpace(Space space) {
        this.secondSpace = space;
    }

    public void setThirdSpace(Space space) {
        this.thirdSpace = space;
    }

    public void setFourthSpace(Space space) {
        this.fourthSpace = space;
    }

    public void setFifthSpace(Space space) {
        this.fifthSpace = space;
    }

    public void setSixthSpace(Space space) {
        this.sixthSpace = space;
    }

    public int getLeafValue() {
        return this.leafValue;
    }

    public int getName() {
        return this.name;
    }

    public boolean getIsEmpty() {
        return this.isEmpty;
    }

    public Tree getTree() {
        return this.tree;
    } 

    public Space getFirstSpace() {
        return this.firstSpace;
    }

    public Space getSecondSpace() {
        return this.secondSpace;
    }

    public Space getThirdSpace() {
        return this.thirdSpace;
    }

    public Space getFourthSpace() {
        return this.fourthSpace;
    }

    public Space getFifthSpace() {
        return this.fifthSpace;
    }

    public Space getSixthSpace() {
        return this.sixthSpace;
    }
}
