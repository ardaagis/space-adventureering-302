package sa302.domain.model;

public class InventorySlot {
    private final int row;
    private final int column;
    private Item item;

    public InventorySlot(int row, int column) { this.row = row; this.column = column; }

    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
    public boolean isEmpty() { return item == null; }
}
