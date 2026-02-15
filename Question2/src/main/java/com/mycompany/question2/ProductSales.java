
package com.mycompany.question2;

public abstract class ProductSales implements IProductSales {
    protected int[][] salesData;

    public ProductSales(int[][] sales) {
        this.salesData = sales;
    }

    @Override
    public int[][] GetProductSales() {
        return salesData;
    }

    @Override
    public abstract double GetAverageSales();

    @Override
    public abstract int GetTotalSales();

    @Override
    public abstract int GetSalesOverLimit();

    @Override
    public abstract int GetSalesUnderLimit();

    @Override
    public abstract int GetProductsProcessed();
}

