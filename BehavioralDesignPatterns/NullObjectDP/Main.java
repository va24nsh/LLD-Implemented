package BehavioralDesignPatterns.NullObjectDP;

public class Main {
    public static void main(String[] args) {
        Database db = new Database();

        db.setEmployee("Vansh", 21);
        db.setEmployee("Manvir", 19);
        db.setEmployee("Kaushal", 19);


        Employee emp_1 = db.getEmployee("Vansh");
        Employee emp_2 = db.getEmployee("Narayan");

        if(!emp_1.isNull()) {
            emp_1.getEmployee();
        } else {
            System.out.print("ERROR in emp_1: ");
            emp_1.getEmployee();
        }

        if(!emp_2.isNull()) {
            emp_2.getEmployee();
        } else {
            System.out.print("ERROR in emp_2: ");
            emp_2.getEmployee();
        }

    }
}
