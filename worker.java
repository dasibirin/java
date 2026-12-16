package Gui;

public class worker {
    int id;
    int salary;
    String name;
    String subject;

    public int getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }



    public String getname() {
        return name;
    }

    public String getSubject() {
        return subject;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }


    public void setLastName(String name) {
        this.name = name;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public worker(int id, int salary, String name, String subject) {
        this.id = id;
        this.salary = salary;
        this.name = name;
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Name: " + name
                + " | Salary: " + salary
                + " | Subject: " + subject;
    }
}
