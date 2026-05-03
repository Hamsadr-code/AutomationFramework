package utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtil {

    @DataProvider(name = "searchData")
    public Object[][] getData() {
        return new Object[][] {

            // Valid
            {"shoes"}, 
        	//{"iphone"}, {"laptops"}, {"nike shoes"}, {"iphone 14"},

            // Invalid
            //{"xyz123"},{"asdfgh"}, {"123456"}, {""}, 
        	{"     "}//,

            // Special chars
            //{"@#$%"}, {"shoe@123"}, {"!!!!"}, {"' OR 1=1"}, {"<script>"},

            // Mixed
            //{"ShOeS"}, {"SHOES"}, {"shoe#nike"}, {"shoe/test"}, {"😊🔥"},

            // Edge
            //{"longproductnameeeeeeeeeeeeeeeee"}, {"wrongspelling"}, {"mobile123"},
            //{"tv"}, {"books"},

            // Add more until 50
            //{"watch"}, {"bag"}, {"tshirt"}, {"saree"}, {"headphones"},
            //{"bluetooth"}, {"monitor"}, {"keyboard"}, {"mouse"}, {"printer"},

            //{"camera"}, {"lens"}, {"tablet"}, {"ipad"}, {"charger"},
            //{"powerbank"}, {"smartwatch"}, {"perfume"}, {"shampoo"}, {"soap"}
        };
    }
}