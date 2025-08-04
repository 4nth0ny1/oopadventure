import java.util.Collections;

public class OOPAdventure {

    public static void main(String[] args) {
        System.out.println("Welcome to the OOP Adventure");

        Item sword = new Item("Destiny's Blade", "Increase power strikes by 5", ItemType.WEAPON);
        Item breast_plate = new Item("Destiny's Breast Plate", "Increase defense of physical strikes by 5", ItemType.ARMOR);

        Item[] starterItems = {sword, breast_plate};
        Human player = new Human("Anthony", "Warrior", 100, RaceEnum.TERRA, starterItems);

//        System.out.print(player.getName() + "\n" + player.getDescription() + "\n" + player.getRace() + "\n" + player.getInventory());

        Item gauntlets = new Item("Destiny's Gauntlets", "Basic Gauntlets", ItemType.ARMOR);
        player.addItem(gauntlets);

        System.out.println(player.getInventory());
        Item new_sword = new Item("Whistling Kitana", "Double attack speed", ItemType.WEAPON);
        player.replaceItem(sword, new_sword);
        System.out.println("----------------------------");

        System.out.println(player.getInventory());

    }
}
