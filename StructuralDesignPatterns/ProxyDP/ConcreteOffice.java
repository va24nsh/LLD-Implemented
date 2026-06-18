package StructuralDesignPatterns.ProxyDP;

public class ConcreteOffice implements OfficeSubject{
    @Override
    public void accessOffice() {
        System.out.println("Congratulations: Access granted to the office.");
    }
}
