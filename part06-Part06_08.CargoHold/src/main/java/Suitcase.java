/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Vicky
 */

import java.util.ArrayList;

public class Suitcase {

    private int maximumWeight;
    private ArrayList<Item> items;

    public Suitcase(int maximumWeight) {
        this.maximumWeight = maximumWeight;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (totalWeight() + item.getWeight() <= this.maximumWeight) {
            this.items.add(item);
        }
    }

    public int totalWeight() {
        int total = 0;

        for (Item item : this.items) {
            total += item.getWeight();
        }

        return total;
    }

    public void printItems() {
        for (Item item : this.items) {
            System.out.println(item);
        }
    }

    public Item heaviestItem() {
        if (this.items.isEmpty()) {
            return null;
        }

        Item heaviest = this.items.get(0);

        for (Item item : this.items) {
            if (item.getWeight() > heaviest.getWeight()) {
                heaviest = item;
            }
        }

        return heaviest;
    }

    @Override
    public String toString() {
        int count = this.items.size();

        if (count == 0) {
            return "no items (" + totalWeight() + " kg)";
        }

        if (count == 1) {
            return "1 item (" + totalWeight() + " kg)";
        }

        return count + " items (" + totalWeight() + " kg)";
    }
}
