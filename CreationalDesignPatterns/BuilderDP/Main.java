package CreationalDesignPatterns.BuilderDP;

public class Main {
    public static void main(String[] args) {
        HomeBuilder builder = new HomeBuilder();

        builder.buyLand("Vansh's expensive 1Cr land");
        builder.buildBase();
        builder.buildWalls();
        builder.buildRoof();
        // builder.buildWindows();
        builder.buildDoor();
        // builder.buildInterior();

        Home myhome = builder.build();

        myhome.getDescription();
    }
}
