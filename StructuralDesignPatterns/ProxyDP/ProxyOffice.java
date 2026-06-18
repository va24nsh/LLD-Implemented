package StructuralDesignPatterns.ProxyDP;

public class ProxyOffice implements OfficeSubject{
    private OfficeSubject office;

    ProxyOffice(String username, String password) {
        // This is usually a fairly simple task done very differently in real projects. 
        // We are only focussing on Proxy Design Pattern RN.
        if(!username.equals("Luc27aV") && !password.equals("vansh123")) {
            office = null;
        } else {
            office = new ConcreteOffice();
        }
    }
    
    @Override
    public void accessOffice() {
        if(office != null) {
            office.accessOffice();   
        } else {
            System.out.println("ACCESS DENIED");
        }
    }
}
