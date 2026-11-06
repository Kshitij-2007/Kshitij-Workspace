// Problem: Maximize knapsack value when fractional items are allowed.

import java.util.Arrays;

class Item {
    int value;
    int weight;

    Item(int value, int weight) {
        this.value = value;
        this.weight = weight;
    }
}

public class FractionalKnapsack {

    public static double maxValue(Item[] items, int capacity) {

        Arrays.sort(items, (a, b) ->
            Double.compare(
                (double) b.value / b.weight,
                (double) a.value / a.weight
            )
        );

        double totalValue = 0.0;

        for (Item item : items) {

            if (capacity >= item.weight) {

                totalValue += item.value;
                capacity -= item.weight;

            } else {

                totalValue += ((double) item.value / item.weight) * capacity;
                break;
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {

        Item[] items = {
            new Item(60, 10),
            new Item(100, 20),
            new Item(120, 30)
        };

        int capacity = 50;

        System.out.println(maxValue(items, capacity));
    }
}