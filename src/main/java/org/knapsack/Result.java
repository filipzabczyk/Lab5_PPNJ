package org.knapsack;

import java.util.ArrayList;
import java.util.List;

public class Result {
    private final List<Integer> items;
    private int totalWeight;
    private int totalValue;

    public Result() {
        this.items = new ArrayList<>();
        this.totalWeight = 0;
        this.totalValue = 0;
    }

    public void addItem(int itemIndex, Item item) {
        items.add(itemIndex);
        totalWeight += item.getWeight();
        totalValue += item.getValue();
    }

    public List<Integer> getItems() {
        return items;
    }

    public int getTotalWeight() {
        return totalWeight;
    }

    public int getTotalValue() {
        return totalValue;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (Integer itemIndex : items) {
            sb.append("No: ").append(itemIndex).append("\n");
        }

        sb.append("Weight: ").append(totalWeight).append("\n");
        sb.append("Value: ").append(totalValue);

        return sb.toString();
    }
}