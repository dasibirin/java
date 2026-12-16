package Gui;

public class SortBySalary extends FindWorker {
    private final int salary;

    public SortBySalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean IsAccept(worker w) {
        return w != null && w.getSalary() == salary;
    }
}
