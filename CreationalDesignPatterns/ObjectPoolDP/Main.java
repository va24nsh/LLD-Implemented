package CreationalDesignPatterns.ObjectPoolDP;

public class Main {
    public static void main(String[] args) {
        ResourcePoolManager rpm = new ResourcePoolManager(3, 6);

        Resource r1 = rpm.getResource();
        Resource r2 = rpm.getResource();

        rpm.releaseResource(r2);
        rpm.releaseResource(r1);

    }
}
