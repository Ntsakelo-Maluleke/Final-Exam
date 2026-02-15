
package com.mycompany.question1;


public abstract class ProductSalesAbstract implements IProductSales{
    
   @Override
   public abstract int TotalSales(int[][]productSales);
   
   @Override
   public abstract double AverageSales(int[][]productSales);
   
   @Override
   public abstract int MaxSale(int[][]productSales);
   
   @Override
   public abstract int MinSale(int[][]productSales);
}
