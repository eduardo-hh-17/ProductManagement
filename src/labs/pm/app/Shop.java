package labs.pm.app;

import labs.pm.data.*;

import java.math.BigDecimal;
import java.sql.Array;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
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
            ProductManager pm = new ProductManager("es-ES");

            pm.printProductReport(101);
            pm.printProductReport(102);
            pm.printProductReport(103);
            pm.printProductReport(104);
            pm.printProductReport(105);
            pm.printProductReport(106);



        pm.createProduct(164, "Komucha", BigDecimal.valueOf(1.99), Rating.NOT_RATED);
        pm.reviewProduct(164, Rating.TWO_STAR, "Looks like tea but easy");
        pm.reviewProduct(164, Rating.FIVE_STAR, "No looks like tea but easy");
        pm.reviewProduct(164, Rating.FOUR_STAR, "No shit");
        pm.reviewProduct(164, Rating.ONE_STAR, "JuShit");
        pm.dumpData();
        pm.restoreData();
        pm.printProductReport(164);
        pm.printProducts(p -> p.getPrice().floatValue() < 2, (p1, p2)
                -> p2.getRating().ordinal() - p1.getRating().ordinal());




//            System.setProperty("java.locale.providers", "HOST,CLDR");

//            Product p1 = pm.createProduct(101, "Tea", BigDecimal.valueOf(1.99), Rating.NOT_RATED);

//            pm.parseProduct("D,101,tea,1.99,0,27/11/26");
//            pm.printProductReport(101);
//            pm.parseReview("101,4,Nice hot cup of tea");
//            pm.parseReview("Despues de esto nos vamos para casa");

//            pm.parseReview("101,4,Nice hot cup of tea");
//            pm.parseReview("101,1,Meh");
//            pm.parseReview("101,1,No esta tan bueno");
//            pm.parseReview("101,5,Is the best hot cup of tea i drink in all my life");
//            pm.parseReview("101,3,Not bad");
//            pm.parseReview("101,4,Really good");



//        Product p2 = pm.createProduct(102, "Coffee",
//                BigDecimal.valueOf(1.99), Rating.NOT_RATED);
//            pm.parseProduct("D,102,Coffee,1.99,0,25/11/26");
//            pm.parseReview("102,3,Coffee was ok");
//            pm.parseReview("102,1,Where is the milk?!");
//            pm.parseReview("102,5,It's perfect with ten spoons of sugar!");

//
//
//
//        Product p3 = pm.createProduct(103, "Cake",
//                BigDecimal.valueOf(3.99), Rating.NOT_RATED,
//                LocalDate.now().plusDays(2));
//        p3 = pm.reviewProduct(103, Rating.FIVE_STAR, "Very nice cake");
//        p3 = pm.reviewProduct(103, Rating.FOUR_STAR,
//                "Good, but I've expected more chocolate");
//        p3 = pm.reviewProduct(103, Rating.FIVE_STAR, "This cake is perfect!");

//
//
//
//
//        Product p4 = pm.createProduct(104, "Cookie",
//                BigDecimal.valueOf(2.99), Rating.NOT_RATED,
//                LocalDate.now());
//        p4 = pm.reviewProduct(104, Rating.THREE_STAR, "Just another cookie");
//        p4 = pm.reviewProduct(104, Rating.THREE_STAR, "Ok");

//
//        Product p5 = pm.createProduct(105, "Hot Chocolate",
//                BigDecimal.valueOf(2.50), Rating.NOT_RATED);
//        p5 = pm.reviewProduct(105, Rating.FOUR_STAR, "Tasty!");
//        p5 = pm.reviewProduct(105, Rating.FOUR_STAR, "No bad at all");

//
//
//
//
//        Product p6 = pm.createProduct(106, "Chocolate",
//                BigDecimal.valueOf(2.50), Rating.NOT_RATED,
//                LocalDate.now().plusDays(3));
//        p6 = pm.reviewProduct(106, Rating.TWO_STAR, "Too sweet");
//        p6 = pm.reviewProduct(106, Rating.THREE_STAR, "Better then cookie");
//        p6 = pm.reviewProduct(106, Rating.TWO_STAR, "Too bitter");
//        p6 = pm.reviewProduct(106, Rating.ONE_STAR, "I don't get it!");



//        for (Product p: pm.products.keySet()){
//            System.out.println("Reseñas de " + p);
//            for (Review r : pm.products.get(p)){
//                System.out.println("\t" + r);
//            }
//
//        }
//        pm.printProducts((pr1,pr2)->
//                        pr1.getRating().ordinal() -
//                        pr2.getRating().ordinal());

//        pm.printProducts((pr1,pr2)->
//                        pr2.getPrice().compareTo(pr1.getPrice()));

//        pm.printProducts(p -> p.getPrice().floatValue() < 2,
//                (pr1,pr2) -> pr2.getRating().ordinal()-pr1.getRating().ordinal());


//        Comparator<Product> priceSorter = (pr1, pr2)->
//                pr2.getPrice().compareTo(pr1.getPrice());
//        Comparator<Product> ratingSorter = (pr1,pr2)->
//                pr2.getRating().ordinal() -
//                            pr1.getRating().ordinal();
//        pm.printProducts(p -> p.getPrice().floatValue() <3,
//                    priceSorter);
//        pm.printProducts(p -> p.getPrice().floatValue() <4,
//                ratingSorter.thenComparing(priceSorter).reversed());

        } catch (ProductManagerException e) {
            Throwable cause = e.getCause();
        }

    }
}



