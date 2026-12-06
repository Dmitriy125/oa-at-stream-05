package config;

import org.aeonbits.owner.Config;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Config.Sources({"classpath:config.properties"})
public interface ProjectConfig extends Config {
    @Key("api.url")
    String apiUrl();

    @Key("base.url")
    String baseUrl();

    @Key("timeout")
    int timeout();

    @Key("logging")
    String logging();

    @Key("login")
    String login();

    @Key("password")
    String password();

    @Key("good.name.prefix")
    @DefaultValue("Item")
    String goodNamePrefix();

    @Key("good.price.min")
    @DefaultValue("10.00")
    double goodPriceMin();

    @Key("good.price.max")
    @DefaultValue("99.99")
    double goodPriceMax();
}
