package sa302.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final int capacity = 16;
    private final List<InventorySlot> slots = new ArrayList<>();

    public Inventory() {
        for (int i = 0; i < capacity; i++) slots.add(new InventorySlot(i / 4, i % 4));
    }

    public Item findItem(int itemID) {
        for (InventorySlot s : slots)
            if (!s.isEmpty() && s.getItem().getItemID() == itemID) return s.getItem();
        return null;
    }

    public boolean hasFreeSlot() {
        for (InventorySlot s : slots) if (s.isEmpty()) return true;
        return false;
    }

    public boolean add(Item item) {
        for (InventorySlot s : slots)
            if (s.isEmpty()) { s.setItem(item); return true; }
        return false;
    }

    public List<Item> getItems() {
        List<Item> items = new ArrayList<>();
        for (InventorySlot s : slots) if (!s.isEmpty()) items.add(s.getItem());
        return items;
    }
}
