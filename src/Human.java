import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Human extends Thing {

    private int health;
    private List<Item> inventory;
    private RaceEnum race;

    public Human (String name, String description, int health, RaceEnum race, Item[] inventory) {
        super(name, description);
        this.health = health;
        this.race = race;
        this.inventory = new ArrayList<>();
        Collections.addAll(this.inventory, inventory);
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }

    public void addItem(Item item) {
        inventory.add(item);
    }

    public void deleteItem(Item item) { // use Iterator b/c of ConcurrentModificationException -> changing the size of the array
        Iterator<Item> iterator = inventory.iterator();
        while(iterator.hasNext()) {
            Item i = iterator.next();
            if (i.getName().equals(item.getName())) {
                iterator.remove();
                break;
            }
        }
    }

    public void replaceItem(Item old_item, Item new_item) { // ok to use for loop, because the size of the array is staying the same.
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).getName().equals(old_item.getName())) {
                inventory.set(i, new_item);
                break;
            }
        }
    }

    public RaceEnum getRace() {
        return race;
    }

    public void setRace(RaceEnum race) {
        this.race = race;
    }
}
