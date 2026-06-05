package com.genzeon.aideveloper.ml;

import java.util.List;

import com.genzeon.aideveloper.ml.Models.CustomerData;
import com.genzeon.aideveloper.ml.Models.FruitData;
import com.genzeon.aideveloper.ml.Models.InsuranceData;
import com.genzeon.aideveloper.ml.Models.RagLookup;

public final class DataRegression {
    private DataRegression() {
    }

    public static List<CustomerData> getCustomerData() {
        return List.of(
                new CustomerData(22, 20000),
                new CustomerData(25, 23000),
                new CustomerData(45, 40000),
                new CustomerData(50, 42000),
                new CustomerData(65, 15000),
                new CustomerData(70, 12000));
    }

    public static List<FruitData> getFruitData() {
        return List.of(
                new FruitData(150, "Red", true, "Apple"),
                new FruitData(130, "Green", true, "Apple"),
                new FruitData(110, "Yellow", false, "Banana"),
                new FruitData(180, "Yellow", false, "Banana"),
                new FruitData(200, "Orange", false, "Orange"),
                new FruitData(220, "Orange", false, "Orange"),
                new FruitData(160, "Green", false, "Mango"),
                new FruitData(170, "Yellow", false, "Mango"),
                new FruitData(12, "Black", false, "Berry"));
    }

    public static List<InsuranceData> getLinearInsuranceData() {
        return List.of(
                new InsuranceData(10, 2000),
                new InsuranceData(20, 2500),
                new InsuranceData(30, 6000),
                new InsuranceData(40, 9000),
                new InsuranceData(50, 11000),
                new InsuranceData(60, 12000),
                new InsuranceData(70, 14000),
                new InsuranceData(80, 16000),
                new InsuranceData(90, 18000),
                new InsuranceData(100, 21000));
    }

    public static List<InsuranceData> getLinearInsuranceDataMultiFeature() {
        return List.of(
                new InsuranceData(10, 110, 70, 2000),
                new InsuranceData(20, 115, 75, 2500),
                new InsuranceData(30, 120, 80, 6000),
                new InsuranceData(40, 125, 82, 9000),
                new InsuranceData(50, 130, 85, 11000),
                new InsuranceData(60, 135, 88, 12500),
                new InsuranceData(70, 140, 90, 18000),
                new InsuranceData(80, 145, 92, 19000),
                new InsuranceData(90, 150, 95, 19500),
                new InsuranceData(100, 155, 98, 21000));
    }

    public static List<InsuranceData> getTestData() {
        return List.of(
                new InsuranceData(80, 16000),
                new InsuranceData(90, 18000),
                new InsuranceData(100, 20000));
    }

    public static List<RagLookup> getRagData() {
        return List.of(
                new RagLookup("Entry level developer with C# and SQL basics", "basic OOP, SQL, and ASP.NET Core questions", null),
                new RagLookup("Experienced backend engineer with APIs and cloud", "advanced Web API, dependency injection, logging, and Azure questions", null),
                new RagLookup("Machine learning learner with Python and data science", "ML fundamentals, model evaluation, NLP, and vector search questions", null));
    }
}
