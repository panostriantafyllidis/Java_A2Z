package gr.aueb.elearn.ch13.ComparatorStreams;

import java.util.*;
import java.util.stream.Collectors;


public class ProductDemo {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        //Arrays.asLists i a "Static" bridge between arrays and list
        products = Arrays.asList(
                new Product("Milk", 2.20, 2),
                new Product("Eggs", 1.5, 5),
                new Product("Honey", 8.30, 3),
                new Product("Oranges",3.50,2)
        );

/*        //#1 Sort products by using Comparable
        Collections.sort(products);
        products.forEach(System.out::println);

        System.out.println();
        System.out.println();

        //#2 Sort products by using Comparator with
        //Anonymous class
        products.sort(new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return o1.getQuantity() - o2.getQuantity();
            }
        });
        products.forEach(System.out::println);

        System.out.println();
        System.out.println();

        //#3 Sort with Lambda
        products.sort((p1, p2) -> p1.getQuantity() - p2.getQuantity());
        products.forEach(System.out::println);

        //same as above but using fewer times the getQuantity
        products.sort(Comparator.comparingInt(Product::getQuantity));

        System.out.println();
        System.out.println();

        //#4 Reverse Sort by price
        products.sort(Comparator.comparingDouble(Product::getPrice).reversed());
        products.forEach(System.out::println);

        System.out.println();
        System.out.println();

        //#5 Sort with Streams
        List<Product> sortedProducts = products
                .stream()
                .sorted(Comparator.comparingInt(Product::getQuantity))
                .collect(Collectors.toList());
        sortedProducts.forEach(System.out::println);

        System.out.println();
        System.out.println();

        */


        //
        List<String> sortedProductsByPrice = products
                .stream()
                .filter(product -> product.getQuantity() ==2)
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .map(Product::getDescription)
                .collect(Collectors.toList());

        sortedProductsByPrice.forEach(System.out::println);

    }
}
