package org.key0.decorator.Szyfr;

public interface DataSource {
    void writeData(String data);
    String readData();
    String getSourceInfo();
}
