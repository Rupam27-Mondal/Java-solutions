package FinancialForecasting;
import java.util.Scanner;

import static FinancialForecasting.ForecastRecursion.predictFutureValue;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Current Value: ");
        double currentValue = sc.nextDouble();

        System.out.print("Enter Growth Rate (%): ");
        double growthRate = sc.nextDouble() / 100;

        System.out.print("Enter Number of Years: ");
        int years = sc.nextInt();

        double futureValue =
                predictFutureValue(currentValue,
                        growthRate,
                        years);

        System.out.printf("Future Value after %d years = %.2f%n",
                years,
                futureValue);

        sc.close();
    }
}
