
package com.mycompany.question1;

public class ProductSales extends ProductSalesAbstract{
    private int total;
    private double average;
    private int max;
    private int min;
    
    @Override
    public int TotalSales(int[][]productSales){
        this.total = 0;
        for (int[] productSale : productSales) {
            for (int j = 0; j < productSale.length; j++) {
                this.total += productSale[j];
            }
        }
        return total;
    }

    @Override
    public double AverageSales(int[][] productSales) {
        this.total = 0;
        int count = 0;

        for (int[] productSale : productSales) {
            for (int j = 0; j < productSale.length; j++) {
                total += productSale[j];
                count++; 
            }
        }
        this.average = Math.round((double) total/count);
        return average;
    }

    @Override
    public int MaxSale(int[][] productSales) {
        this.max = Integer.MIN_VALUE;
        
        for (int[] productSale : productSales) {
            for (int j = 0; j < productSale.length; j++) {
               if (productSale[j] > max) {
                    max = productSale[j];
                } 
            }
        }
        return max;
    }

    @Override
    public int MinSale(int[][] productSales) {
        this.min = Integer.MAX_VALUE;
        
        for (int[] productSale : productSales) {
               for (int j = 0; j < productSale.length; j++) {
                  if (productSale[j] < min) {
                       min = productSale[j];
                   } 
               }
           }
        return min;
    }
}
