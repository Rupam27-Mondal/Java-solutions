package EcommercePlatformSearch;

import java.util.Scanner;

import static EcommercePlatformSearch.BinarySearch.binarySearch;
import static EcommercePlatformSearch.LinearSearch.linearSearch;

public class Main {

    static void main(String[] args) {

        Product[] products = new Product[]{
            new Product(1 , "Laptop", "Electronics"),
                new Product(2 , "Mobile", "Electronics"),
                new Product(3 , "Refrigerator", "Electronics"),
                new Product(4 , "Shoe", "Fashion"),
                new Product(5, "Watch", "Accessories")
        };

        Scanner sc = new Scanner(System.in);
        int targetId = sc.nextInt();
        sc.nextLine();

        Product result1 = linearSearch(products, targetId);

        System.out.println("Linear Search Result:");
        System.out.println(result1);

        // Binary Search
        Product result2 = binarySearch(products, targetId);

        System.out.println("\nBinary Search Result:");
        System.out.println(result2);


    }
}
