// File: Item.java
public class Item extends Thing {

    private ItemType itemType;

    public Item(String name, String description, ItemType itemType) {
        super(name, description);
        this.itemType = itemType;
    }

    @Override
    public String toString() {
        return name + " (" + itemType + "): " + description;
    }

    public ItemType getItemType() {
        return itemType;
    }

    public void setItemType(ItemType itemType) {
        this.itemType = itemType;
    }
}