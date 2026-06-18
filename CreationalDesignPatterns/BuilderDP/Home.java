package CreationalDesignPatterns.BuilderDP;

public class Home {
    private String land;
    private boolean base;
    private boolean walls;
    private boolean roof;
    private boolean windows;
    private boolean door;
    private boolean interior;

    Home(String land, boolean base, boolean walls, boolean roof, boolean windows, boolean door, boolean interior) {
        this.land = land;
        this.base = base;
        this.walls = walls;
        this.roof = roof;
        this.windows = windows;
        this.door = door;
        this.interior = interior;
    }

    public void getDescription() {
        System.out.println("The home is on land: " + land + " with ");
        System.out.println("Base " + base);
        System.out.println("Walls " + walls);
        System.out.println("Roof " + roof);
        System.out.println("Windows " + windows);
        System.out.println("Door " + door);
        System.out.println("Interior " + interior);
    }
}
