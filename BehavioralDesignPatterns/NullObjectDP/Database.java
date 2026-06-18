package BehavioralDesignPatterns.NullObjectDP;

import java.util.HashMap;
import java.util.Map;

public class Database {
    Map<String, Employee> db;

    Database() {
        db = new HashMap<>();
    }

    public void setEmployee(String name, int age) {
        Employee new_employee = new RealEmployee(name, age);
        db.put(name, new_employee);
    }

    public Employee getEmployee(String name) {
        if(db.containsKey(name)) {
            Employee emp = db.get(name);
            return emp;
        } else {
            return new NullEmployee();
        }
    }
}
