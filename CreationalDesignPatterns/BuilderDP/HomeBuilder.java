package CreationalDesignPatterns.BuilderDP;

public class HomeBuilder {
    private String land;
    private boolean base;
    private boolean walls;
    private boolean roof;
    private boolean windows;
    private boolean door;
    private boolean interior;

    public HomeBuilder buyLand(String land_name) {
        this.land = land_name;
        return this;
    }

    public HomeBuilder buildBase() {
        this.base = true;
        return this;
    }

    public HomeBuilder buildWalls() {
        this.walls = true;
        return this;
    }

    public HomeBuilder buildRoof() {
        this.roof = true;
        return this;
    }

    public HomeBuilder buildWindows() {
        this.windows = true;
        return this;
    }

    public HomeBuilder buildDoor() {
        this.door = true;
        return this;
    }

    public HomeBuilder buildInterior() {
        this.interior = true;
        return this;
    }

    public Home build() {
        return new Home(land, base, walls, roof, windows, door, interior);
    }
}
