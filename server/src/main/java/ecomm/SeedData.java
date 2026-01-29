package ecomm;

import java.time.LocalDateTime;
import net.datafaker.Faker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SeedData {
  private static final Logger log = LoggerFactory.getLogger(SeedData.class);

  public static void seed() {
    log.info("Seeding DB");
    DB.get().useHandle(h -> {
      Faker faker = new Faker();
      var sql = """
              INSERT INTO product (name, description, price, stock_quantity, category, image_url, url_slug, sku, created_at, updated_at)
              VALUES (:name, :desc, :price, :quantity, :cat, null, :slug, :sku, DEFAULT, DEFAULT);
            """;
      var b = h.prepareBatch(sql);
      for (int i = 0; i < 100_000L; i++) {
        var brand = faker.brand().sport();
        var procuctName = faker.commerce().productName();
        var desc = faker.lorem().sentence(7);
        var sku = faker.expression("#{letterify '?????????', 'true'}");
        var slug = (brand + "_" + procuctName).toLowerCase().replace(" ", "-") + "_" + sku;
         b.bind("name", brand + " " + procuctName)
         .bind("desc", desc)
         .bind("price", Double.valueOf(faker.commerce().price(20, 400)))
         .bind("quantity", 100)
         .bind("cat", "Sports")
         .bind("sku", sku)
         .bind("slug", slug)
          .add();

         if (i % 1000 == 0){
           b.execute();
         }
      }
    });

  }

  void main() {
    var start = System.currentTimeMillis();
    log.info("Seeding");
    seed();
    var end = System.currentTimeMillis();
    log.info("Time elapsed: {}", end - start);
  }
}
