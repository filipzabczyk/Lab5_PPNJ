package org.knapsack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Problem {
    private final int n;
    private final Random random;
    private final List<Item> items;

    public Problem(int n, int seed, int lowerBound, int upperBound) {
        this.n = n;
        this.random = new Random(seed);
        this.items = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int value = random.nextInt(upperBound - lowerBound + 1) + lowerBound;
            int weight = random.nextInt(upperBound - lowerBound + 1) + lowerBound;

            items.add(new Item(value, weight));
        }
    }

    public List<Item> getItems() {
        return items;
    }

    public Result solve(int capacity) {
        Result result = new Result();

        List<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {
            indexes.add(i);
        }

        indexes.sort(Comparator.comparingDouble(
                (Integer i) -> items.get(i).getRatio()
        ).reversed());

        int remainingCapacity = capacity;

        for (Integer index : indexes) {
            Item item = items.get(index);

            while (item.getWeight() <= remainingCapacity) {
                result.addItem(index, item);
                remainingCapacity -= item.getWeight();
            }
        }

        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);

            sb.append("No: ")
                    .append(i)
                    .append(" v: ")
                    .append(item.getValue())
                    .append(" w: ")
                    .append(item.getWeight())
                    .append("\n");
        }

        return sb.toString();
    }
}