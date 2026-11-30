package labs.pm.app;

import labs.pm.data.*;

import java.math.BigDecimal;
import java.sql.Array;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/**
 * {@code Shop} class represent a navigation that manage products
 * @version 4.0
 * @author oracle
 */
public class Shop {


    public static void main(String[] args) {


        try {
         ProductManager pm = ProductManager.getInstance();
         AtomicInteger clientCount = new AtomicInteger(0);
         Callable<String> client = () ->{
             String clientId = "Client "+clientCount.incrementAndGet();
             String threadName = Thread.currentThread().getName();
             int productId = ThreadLocalRandom.current().nextInt(63)+101;
             String languageTag =
                     ProductManager.getSupportedLocales()
                                   .stream()
                                   .skip(ThreadLocalRandom.current().nextInt(4))
                                   .findFirst().get();

             StringBuilder log = new StringBuilder();
             log.append(clientId+" "+threadName+"\n-\tstart of log\t-\n");
             //calls to ProductManager methods will be added here
             log.append("\n-\tend of log\t-\n");
             log.append(pm.getDiscount(languageTag)
                     .entrySet()
                     .stream()
                     .map(entry ->entry.getKey()+"\t"+entry.getValue())
                     .collect(Collectors.joining("\n")));
             Product product = pm.reviewProduct(productId,
                                Rating.FOUR_STAR, "Yet another review");
             //TODO pág 329

             return log.toString();

         };

        } catch (ProductManagerException e) {
            Throwable cause = e.getCause();
        }

    }
}



