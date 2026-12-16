package Gui;

public class SortBySubject extends FindWorker {
    private final String subject;

    public SortBySubject(String subject) {
        this.subject = subject;
    }

    public SortBySubject(Subs subject) {
        this.subject = subject == null ? null : subject.name();
    }

    @Override
    public boolean IsAccept(worker w) {
        return w != null
                && w.getSubject() != null
                && w.getSubject().equalsIgnoreCase(subject);
    }
}
