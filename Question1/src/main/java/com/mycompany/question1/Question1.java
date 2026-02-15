
package com.mycompany.question1;

public class Question1 {

    public static void main(String[] args) {
        String[] years = { "Year 1", "Year 2"};
        int[][] productSales = {
                { 300, 150, 700 },
                { 250, 200, 600},
        };

        String col1Heading = "Quarter 1";
        String col2Heading = "Quarter 2";
        String col3Heading = "Quarter 3";
        
        String[] reportLinesFormatted = {
                "Total Sales: ",
                "Average Sales: ",
                "Maximum Sale: ",
                "Minimum Sale: "
        };
        
        ProductSales product = new ProductSales();
        int total = product.TotalSales(productSales);
        double average = product.AverageSales(productSales);
        int max = product.MaxSale(productSales);
        int min = product.MinSale(productSales);

        Object[] reportValues = {total, average, max, min};
        System.out.println("-----------------------------------------------------------------------------------------------------------------");

        System.out.printf("%-20s | %-25s | %-25s | %-25s %n",
                "",
                col1Heading,
                col2Heading,
                col3Heading);

        System.out.println("-----------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < productSales.length; i++) {
            System.out.printf("%-20s | %-25s | %-25s | %-25s %n",
                    years[i],
                    productSales[i][0],
                    productSales[i][1],
                    productSales[i][2]);
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        
        for (int i = 0; i < reportLinesFormatted.length; i++) {
            System.out.printf("%-20s %-10s %n", reportLinesFormatted[i], reportValues[i]);
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
    }
}
