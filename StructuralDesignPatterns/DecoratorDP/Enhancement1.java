package StructuralDesignPatterns.DecoratorDP;

public class Enhancement1  extends AbstractEnhancement {
    Enhancement1(BaseFeature bf) {
        super(bf);
    }

    @Override
    public void getDescription() {
        System.out.print("This is enhancement 1 on ");
        super.bf.getDescription();
    }

    @Override
    public double getPrice() {
        System.out.println("Enhencement 1 costs $9.9");
        return super.bf.getPrice() + 9.9;
    }
}
