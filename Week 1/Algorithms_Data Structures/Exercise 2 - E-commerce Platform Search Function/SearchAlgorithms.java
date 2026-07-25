import java.util.Arrays;
import java.util.Comparator;

/**
 * Exercise 2: E-commerce Platform Search Function
 *
 * ---- ASYMPTOTIC NOTATION & BIG O ----
 *
 * Big O Notation:
 * Big O notation is a mathematical notation used to describe the upper bound of an algorithm's
 * time complexity (or space complexity). It characterizes functions according to their growth rates
 * and helps us understand how an algorithm's performance scales as the input size increases.
 *
 * For example:
 *   O(1)       - Constant time: performance does not depend on input size.
 *   O(log n)   - Logarithmic time: performance grows logarithmically with input size.
 *   O(n)       - Linear time: performance grows linearly with input size.
 *   O(n log n) - Linearithmic time: common in efficient sorting algorithms.
 *   O(n^2)     - Quadratic time: performance grows quadratically.
 *
 * Best, Average, and Worst-Case Scenarios for Search Operations:
 *
 *   Linear Search:
 *     - Best Case:    O(1)   — Target element is at the first position.
 *     - Average Case: O(n)   — Target element is somewhere in the middle (on average n/2 comparisons).
 *     - Worst Case:   O(n)   — Target element is at the last position or not present.
 *
 *   Binary Search:
 *     - Best Case:    O(1)     — Target element is at the middle position.
 *     - Average Case: O(log n) — The search space is halved with each comparison.
 *     - Worst Case:   O(log n) — The search space is halved until one element remains.
 *     - Prerequisite: The array must be sorted.
 */
public class SearchAlgorithms {

    /**
     * Linear Search: Sequentially checks each element in the array.
     *
     * @param products Array of Product objects to search through.
     * @param targetName The product name to search for.
     * @return The Product if found, null otherwise.
     */
    public static Product linearSearch(Product[] products, String targetName) {
        for (Product product : products) {
            if (product.getProductName().equalsIgnoreCase(targetName)) {
                return product;
            }
        }
        return null; // Not found
    }

    /**
     * Binary Search: Searches a sorted array by repeatedly dividing the search interval in half.
     * The array MUST be sorted by productName (case-insensitive) before calling this method.
     *
     * @param products Sorted array of Product objects.
     * @param targetName The product name to search for.
     * @return The Product if found, null otherwise.
     */
    public static Product binarySearch(Product[] products, String targetName) {
        int low = 0;
        int high = products.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comparison = products[mid].getProductName().compareToIgnoreCase(targetName);

            if (comparison == 0) {
                return products[mid]; // Found
            } else if (comparison < 0) {
                low = mid + 1; // Search right half
            } else {
                high = mid - 1; // Search left half
            }
        }
        return null; // Not found
    }

    public static void main(String[] args) {
        // Create an array of products
        Product[] products = {
            new Product(1, "Laptop", "Electronics"),
            new Product(2, "Smartphone", "Electronics"),
            new Product(3, "Desk Chair", "Furniture"),
            new Product(4, "Headphones", "Electronics"),
            new Product(5, "Coffee Maker", "Appliances"),
            new Product(6, "Backpack", "Accessories"),
            new Product(7, "Monitor", "Electronics"),
            new Product(8, "Keyboard", "Electronics"),
            new Product(9, "Notebook", "Stationery"),
            new Product(10, "Water Bottle", "Accessories")
        };

        // ----- LINEAR SEARCH -----
        System.out.println("===== LINEAR SEARCH =====");
        String target1 = "Headphones";
        Product result1 = linearSearch(products, target1);
        System.out.println("Searching for '" + target1 + "': " +
                (result1 != null ? result1 : "Not Found"));

        String target2 = "Tablet";
        Product result2 = linearSearch(products, target2);
        System.out.println("Searching for '" + target2 + "': " +
                (result2 != null ? result2 : "Not Found"));

        // ----- BINARY SEARCH -----
        // Sort the array by productName for binary search
        Product[] sortedProducts = Arrays.copyOf(products, products.length);
        Arrays.sort(sortedProducts, Comparator.comparing(p -> p.getProductName().toLowerCase()));

        System.out.println("\n===== BINARY SEARCH (sorted array) =====");
        System.out.println("Sorted order:");
        for (Product p : sortedProducts) {
            System.out.println("  " + p);
        }

        String target3 = "Monitor";
        Product result3 = binarySearch(sortedProducts, target3);
        System.out.println("\nSearching for '" + target3 + "': " +
                (result3 != null ? result3 : "Not Found"));

        String target4 = "Camera";
        Product result4 = binarySearch(sortedProducts, target4);
        System.out.println("Searching for '" + target4 + "': " +
                (result4 != null ? result4 : "Not Found"));

        // ----- ANALYSIS -----
        System.out.println("\n===== ANALYSIS =====");
        System.out.println("Time Complexity Comparison:");
        System.out.println("+----------------+------------+--------------+------------+");
        System.out.println("| Algorithm      | Best Case  | Average Case | Worst Case |");
        System.out.println("+----------------+------------+--------------+------------+");
        System.out.println("| Linear Search  |   O(1)     |    O(n)      |   O(n)     |");
        System.out.println("| Binary Search  |   O(1)     |    O(log n)  |   O(log n) |");
        System.out.println("+----------------+------------+--------------+------------+");
        System.out.println();
        System.out.println("Recommendation for E-commerce Platform:");
        System.out.println("  Binary Search is more suitable for the e-commerce platform because:");
        System.out.println("  1. Product catalogs are large (thousands/millions of products),");
        System.out.println("     making O(log n) significantly faster than O(n).");
        System.out.println("  2. Product data can be maintained in sorted order (e.g., by name)");
        System.out.println("     since catalog updates are less frequent than searches.");
        System.out.println("  3. For n = 1,000,000 products, linear search may need up to");
        System.out.println("     1,000,000 comparisons, while binary search needs at most ~20.");
        System.out.println("  4. However, if the data changes very frequently and cannot be kept");
        System.out.println("     sorted, linear search may be acceptable for small datasets.");
    }
}
