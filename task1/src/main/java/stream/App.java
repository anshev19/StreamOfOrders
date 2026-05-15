package stream;

import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collectors;

/**
 * StreamOfOrders
 */
public class App {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        System.out.println("Заказы по продуктам:");
        Map<String, List<Order>> orderMap = orders.stream()
                .collect(Collectors.groupingBy(Order::getProduct));
        orderMap.forEach((k, v) -> System.out.println(k + ": " + v));

        System.out.println();
        System.out.println("Общая цена заказов по группам продуктов:");
        Map<String, Double> groupTotalPriceMap = orders.stream()
                .collect(Collectors.groupingBy(Order::getProduct, Collectors.summingDouble(Order::getCost)));
        groupTotalPriceMap.forEach((k, v) -> System.out.println(k + ": " + v));

        System.out.println();
        System.out.println("Продукты по убыванию общей стоимости:");

        TreeMap<Double, List<String>> groupTotalPriceSortedMap = groupTotalPriceMap.entrySet().stream()
                .collect(Collectors.groupingBy(
                        Map.Entry::getValue,
                        TreeMap::new,
                        Collectors.mapping(Map.Entry::getKey, Collectors.toList())));
        groupTotalPriceSortedMap.descendingMap()
                .forEach((k, v) -> System.out.println(k + ": " + v));

        System.out.println();
        System.out.println("Три самых дорогих продукта:");
        TreeMap<Double, List<String>> topPriceProductMap = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCost,
                        () -> new TreeMap<>(Collections.reverseOrder()),
                        Collectors.mapping(Order::getProduct, Collectors.toList())))
                .entrySet().stream()
                .limit(3)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        () -> new TreeMap<>(Collections.reverseOrder())));
        topPriceProductMap.forEach((k, v) -> System.out.println(k + ": " + v));
        Double sumTopPrice = topPriceProductMap.keySet().stream().mapToDouble(Double::doubleValue).sum();
        System.out.println("Общая стоимость трёх самых дорогих продукта:");
        System.out.println(sumTopPrice);
    }
}
