package com.mycompany.question2;

public class SalesLogic extends ProductSales {

    public SalesLogic(int[][] sales) {
        super(sales);
    }

    @Override
    public double GetAverageSales() {
        int total = 0;
        int count = 0;
        for (int[] row : salesData) {
            for (int val : row) {
                total += val;
                count++;
            }
        }
        return (double) total / count;
    }

    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int[] row : salesData) {
            for (int val : row) {
                total += val;
            }
        }
        return total;
    }

    @Override
    public int GetSalesOverLimit() {
        int limit = 500; // Sales limit
        int count = 0;
        for (int[] row : salesData) {
            for (int val : row) {
                if (val > limit) count++;
            }
        }
        return count;
    }

    @Override
    public int GetSalesUnderLimit() {
        int limit = 500; // Sales limit
        int count = 0;
        for (int[] row : salesData) {
            for (int val : row) {
                if (val < limit) count++;
            }
        }
        return count;
    }

    @Override
    public int GetProductsProcessed() {
        return salesData.length;
    }
}
