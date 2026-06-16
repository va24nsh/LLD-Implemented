package StructuralDesignPatterns.DecoratorDP;

public class Enhancement2 extends AbstractEnhancement {
    Enhancement2(BaseFeature bf) {
        super(bf);
    }

    @Override
    public void getDescription() {
        System.out.print("This is enhancement 2 on ");
        super.bf.getDescription();
    }

    @Override
    public double getPrice() {
        System.out.println("Enhencement 2 costs $19.9");
        return super.bf.getPrice() + 19.9;
    }
}
