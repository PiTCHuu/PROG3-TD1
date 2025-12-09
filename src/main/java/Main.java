import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataRetriever dataRetriever = new DataRetriever();

        System.out.println("=== TEST 1: getAllCategories() ===");
        List<Category> allCategories = dataRetriever.getAllCategories();
        allCategories.forEach(System.out::println);
        System.out.println();

        System.out.println("=== TEST 2: getProductList(page, size) ===");
        System.out.println("Page 1, Size 2:");
        List<Product> page1 = dataRetriever.getProductList(1, 2);
        page1.forEach(System.out::println);

        System.out.println("\nPage 2, Size 2:");
        List<Product> page2 = dataRetriever.getProductList(2, 2);
        page2.forEach(System.out::println);
        System.out.println();

        System.out.println("=== TEST 3: getProductsByCriteria avec filtres ===");

        System.out.println("\n1. Recherche 'Dell':");
        List<Product> dellProducts = dataRetriever.getProductsByCriteria("Dell", null, null, null);
        dellProducts.forEach(System.out::println);

        System.out.println("\n2. Recherche catégorie 'info':");
        List<Product> infoProducts = dataRetriever.getProductsByCriteria(null, "info", null, null);
        infoProducts.forEach(System.out::println);

        System.out.println("\n3. Recherche 'iPhone' et catégorie 'mobile':");
        List<Product> iphoneMobileProducts = dataRetriever.getProductsByCriteria("iPhone", "mobile", null, null);
        iphoneMobileProducts.forEach(System.out::println);

        System.out.println("\n4. Recherche entre 2024-02-01 et 2024-03-01:");
        Instant minDate = LocalDateTime.of(2024, 2, 1, 0, 0).toInstant(ZoneOffset.UTC);
        Instant maxDate = LocalDateTime.of(2024, 3, 1, 23, 59, 59).toInstant(ZoneOffset.UTC);
        List<Product> dateFilteredProducts = dataRetriever.getProductsByCriteria(null, null, minDate, maxDate);
        dateFilteredProducts.forEach(System.out::println);

        System.out.println("\n5. Tous les produits (pas de filtre):");
        List<Product> allProducts = dataRetriever.getProductsByCriteria(null, null, null, null);
        allProducts.forEach(System.out::println);
        System.out.println();

        System.out.println("=== TEST 4: getProductsByCriteria avec pagination ===");

        System.out.println("\n1. Page 1, Size 10 (tous les produits):");
        List<Product> page1All = dataRetriever.getProductsByCriteria(null, null, null, null, 1, 10);
        page1All.forEach(System.out::println);

        System.out.println("\n2. Recherche 'Dell', Page 1, Size 5:");
        List<Product> dellPage1 = dataRetriever.getProductsByCriteria("Dell", null, null, null, 1, 5);
        dellPage1.forEach(System.out::println);

        System.out.println("\n3. Catégorie 'informatique', Page 1, Size 10:");
        List<Product> infoPage1 = dataRetriever.getProductsByCriteria(null, "informatique", null, null, 1, 10);
        infoPage1.forEach(System.out::println);
    }
}