package Gui;

public class SortByName extends FindWorker {
    private final String name;

    public SortByName(String name) {
        this.name = name;
    }

    @Override
    public boolean IsAccept(worker w) {
        return w != null
                && w.getname() != null
                && w.getname().equalsIgnoreCase(name);
    }
}
