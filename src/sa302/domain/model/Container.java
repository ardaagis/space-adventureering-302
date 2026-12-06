package sa302.domain.model;

public class Container {
    private boolean isLocked;
    private boolean isOpen;

    public void unlock() { isLocked = false; }
    public boolean isLocked() { return isLocked; }
    public boolean isOpen() { return isOpen; }
}
