@Repository
public interface ProductRepository  extends JpaRepository<Product, String> {
    List<Product> findBySku(String sku);
    boolean existsBySku(String sku);
}