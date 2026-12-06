package config;

import org.aeonbits.owner.ConfigFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class ConfigReader {

    public static final ProjectConfig CONFIG = ConfigFactory.create(ProjectConfig.class);

    public static String getGoodName() {
        String randomUUID = UUID.randomUUID().toString().substring(0, 6);
        return CONFIG.goodNamePrefix() + randomUUID;
    }

    public static double getGoodPrice() {
        double price = ThreadLocalRandom.current().nextDouble(CONFIG.goodPriceMin(), CONFIG.goodPriceMax());
        return BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public static void printConfig() {
        System.out.println("URL тестового стенда: " + CONFIG.apiUrl());
        System.out.println("Тайм-аут для поиска элементов: " +CONFIG.timeout());
        System.out.println("Уровень логирования: " + CONFIG.logging());
        System.out.println("Наименование стартового товара: " +getGoodName());
        System.out.println("Цена стартового товара: " + getGoodPrice());
    }
}
