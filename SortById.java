package Gui;

public class SortById extends FindWorker {
    private final int id;

    public SortById(int id) {
        this.id = id;
    }

    @Override
    public boolean IsAccept(worker w) {
        return w != null && w.getId() == id;
    }
}
