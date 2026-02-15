
package com.mycompany.question1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ProductSalesTest {
    private final int[][] sales = {{12, 15, 18},
                                   {55, 80, 100}
                                    };
    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        ProductSales product = new ProductSales();
        double mean = product.AverageSales(sales);
        assertEquals(47.0, mean, 0.0001);
    }
    
    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        ProductSales product = new ProductSales();
        int total = product.TotalSales(sales);
        assertEquals(280, total);
    }
}
