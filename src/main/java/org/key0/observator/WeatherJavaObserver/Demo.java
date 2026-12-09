package org.key0.observator.WeatherJavaObserver;

public class Demo {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);

        System.out.println("--- First measurement ---");
        weatherData.setMeasurements(80, 65, 30.4f);

        System.out.println("\n--- Second measurement ---");
        weatherData.setMeasurements(82, 70, 29.2f);

        System.out.println("\n--- Third measurement ---");
        weatherData.setMeasurements(78, 90, 29.2f);
    }
}
