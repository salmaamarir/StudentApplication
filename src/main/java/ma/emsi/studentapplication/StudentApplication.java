package ma.emsi.studentapplication;

import ma.emsi.studentapplication.Repository.ProductRepository;
import ma.emsi.studentapplication.entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class StudentApplication implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // --- 1. AJOUTER des produits ---
        productRepository.save(new Product(null, "Computer", 4300.0, 3));
        productRepository.save(new Product(null, "Printer", 1200.0, 4));
        productRepository.save(new Product(null, "Smart Phone", 3200.0, 32));

        // --- 2. CONSULTER tous les produits ---
        System.out.println("Liste complète des produits :");
        List<Product> productList = productRepository.findAll();
        productList.forEach(p -> {
            System.out.println(p.toString());
        });

        System.out.println("--------------------");

        // --- 3. CONSULTER un produit spécifique (ex: ID 1) ---
        Product p = productRepository.findById(1L).get();
        System.out.println("Produit ID=1 : " + p.getName());

        System.out.println("--------------------");

        // --- 4. CHERCHER des produits ---
        // Recherche par mot-clé (contenant 'C')
        System.out.println("Produits contenant 'C' :");
        List<Product> productList2 = productRepository.search("%C%");
        productList2.forEach(System.out::println);

        // Recherche par prix (> 3000)
        System.out.println("Produits avec prix > 3000 :");
        List<Product> productList3 = productRepository.findByPriceGreaterThan(3000);
        productList3.forEach(System.out::println);

        System.out.println("--------------------");

        // --- 5. METTRE À JOUR un produit ---
        System.out.println("Mise à jour du prix du produit ID 1...");
        Product productToUpdate = productRepository.findById(1L).get();
        productToUpdate.setPrice(5000.0);
        productRepository.save(productToUpdate); // save() fait un update si l'ID existe
        System.out.println("Nouveau prix : " + productRepository.findById(1L).get().getPrice());

        System.out.println("--------------------");

        // --- 6. SUPPRIMER un produit ---
        // System.out.println("Suppression du produit ID 2...");
        // productRepository.deleteById(2L);
    }
}