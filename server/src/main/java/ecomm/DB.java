package ecomm;

import io.avaje.config.Config;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.statement.Slf4JSqlLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DB {
  private static final Logger log = LoggerFactory.getLogger(DB.class);
  private static final String DB_USER = Config.get("DB_USER");
  private static final String DB_PASS = Config.get("DB_PASS");
  private static final String DB_HOST = Config.get("DB_HOST");
  private static final String DB_PORT = Config.get("DB_PORT");
  private static final Jdbi jdbi = Jdbi.create("jdbc:postgresql://"+DB_HOST+":"+DB_PORT+"/ecomm", DB_USER, DB_PASS)
                                       .setSqlLogger(new Slf4JSqlLogger(log));
  private DB() {}

  public static Jdbi get() {
    return jdbi;
  }
}
