package org.key0.observator.Weather;

public interface Observer {
    void update(float temp, float humidity, float pressure);
}
