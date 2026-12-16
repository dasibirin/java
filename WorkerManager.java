package Gui;

import java.util.ArrayList;
import java.util.Collection;

public class WorkerManager {
    private static WorkerManager instance;
    private final Collection<worker> workers;

    private WorkerManager() {
        workers = new ArrayList<>();
    }

    public static WorkerManager getInstance() {
        if (instance == null) {
            instance = new WorkerManager();
        }
        return instance;
    }

    public void addWorker(worker w) {
        if (w != null) {
            workers.add(w);
        }
    }

    public Collection<worker> find(FindWorker filter) {
        Collection<worker> found = new ArrayList<>();

        if (filter == null) {
            return found;
        }

        for (worker w : workers) {
            if (filter.IsAccept(w)) {
                found.add(w);
            }
        }

        return found;
    }
}
