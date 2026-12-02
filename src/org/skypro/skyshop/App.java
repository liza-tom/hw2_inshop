package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.article.SearchEngine;
import org.skypro.skyshop.article.Searchable;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.exceptions.BestResultNotFound;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;

public class App {
    public static void main(String[] args) {
        Product bread = null;
        Product milk = null;
        Product cheese = null;
        Product tea = null;
        Product apple = null;
        Product coffee = null;
        try {
            bread = new SimpleProduct("Bread", -2);
        } catch (IllegalArgumentException illegalArgumentException){
            System.out.println(illegalArgumentException.getMessage());
        }
        try {
            milk = new SimpleProduct("   ", 90);
        } catch (IllegalArgumentException illegalArgumentException){
            System.out.println(illegalArgumentException.getMessage());
        }
        try {
            cheese = new DiscountedProduct("Cheese", 300, 200);
        } catch (IllegalArgumentException illegalArgumentException){
            System.out.println(illegalArgumentException.getMessage());
        }
        try {
            tea = new FixPriceProduct("Tea");
        } catch (IllegalArgumentException illegalArgumentException){
            System.out.println(illegalArgumentException.getMessage());
        }
        try {
            apple = new DiscountedProduct("Apple", 120, 50);
        } catch (IllegalArgumentException illegalArgumentException){
            System.out.println(illegalArgumentException.getMessage());
        }
        try {
            coffee = new FixPriceProduct("Coffee");
        } catch (IllegalArgumentException illegalArgumentException){
            System.out.println(illegalArgumentException.getMessage());
        }

        ProductBasket basket = new ProductBasket();

        System.out.println("Add product");
        basket.addProduct(bread);
        basket.addProduct(milk);
        basket.addProduct(cheese);
        basket.addProduct(tea);
        basket.addProduct(apple);

        System.out.println("Print basket");
        basket.printBasket();


        SearchEngine searcher = new SearchEngine(10);
        searcher.add(bread);
        searcher.add(milk);
        searcher.add(cheese);
        searcher.add(tea);
        searcher.add(apple);
        searcher.add(coffee);
         Article milkArt = new Article("Milk", "the most healthy is 2,5");
        System.out.println(milkArt.getContentType());
        System.out.println(milkArt);
        Article cheeseArt = new Article("Cheese", "the most delicious cheese for wine");
        searcher.add(milkArt);
        searcher.add(cheeseArt);
        Article teaArt = new Article("The best tea", "Tea is... ");
        searcher.add(teaArt);
        Searchable[] result1 = searcher.search("Milk");
        for (Searchable s : result1) {
            if (s != null) {
                System.out.println(s.getStringRepresentation());
            }
        }
        Searchable[] result2 = searcher.search("Bread");
        for (Searchable s : result2) {
            if (s != null) {
                System.out.println(s.getStringRepresentation());
            }
        }
        Searchable[] result3 = searcher.search("null");
        for (Searchable s : result3) {
            if (s != null) {
                System.out.println(s.getStringRepresentation());
            }
        }
        Searchable[] result4 = searcher.search("Tea");
        for (Searchable s : result4) {
            if (s != null) {
                System.out.println(s.getStringRepresentation());
            }
        }

        //exceptions
        System.out.println("-----mostCommon------");
        try{
            System.out.println(searcher.mostCommon("Tea"));
        } catch (BestResultNotFound bestResultNotFound){
            System.out.println(bestResultNotFound.getMessage());
        }
        try{
            System.out.println(searcher.mostCommon("apppple"));
        } catch (BestResultNotFound bestResultNotFound){
            System.out.println(bestResultNotFound.getMessage());
        }


    }
}