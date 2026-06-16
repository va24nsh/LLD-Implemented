package StructuralDesignPatterns.DecoratorDP;

public abstract class AbstractEnhancement implements BaseFeature { // `is-a` relation with BaseFeature
    // `has-a` relation with BaseFeature 
    BaseFeature bf;

    AbstractEnhancement(BaseFeature bf) {
        this.bf = bf;
    }
}
