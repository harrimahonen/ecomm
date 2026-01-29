
package ecomm;

import io.javalin.Javalin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AppServer {
  Logger log = LoggerFactory.getLogger(AppServer.class);
  void main() {
    var result = DB.get().withHandle(h -> h.createQuery("select 1").mapTo(Integer.class).list());
    log.info("DB status: {}", result.getFirst());
    Javalin app = Javalin.create(config -> {
      config.showJavalinBanner = false;
    }).start(8000);
    app.get("/", ctx -> ctx.result("Hello World"));
  }
}
