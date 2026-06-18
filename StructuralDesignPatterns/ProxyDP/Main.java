package StructuralDesignPatterns.ProxyDP;

public class Main {
    public static void main(String[] args) {
        // Play around with the credentials here to see the results.
        OfficeSubject office = new ProxyOffice("luc27aV", "vansh13");

        office.accessOffice();
    }
}
