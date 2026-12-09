package org.key0.decorator.Szyfr;

public class MemoryDataSource implements DataSource {
    private String storage = "";
    private final String bufferName;

    public MemoryDataSource(String bufferName) {
        this.bufferName = bufferName;
    }

    @Override
    public void writeData(String data) {
        this.storage = data;
    }

    @Override
    public String readData() {
        return this.storage;
    }

    @Override
    public String getSourceInfo() {
        return "PamięćRAM[" + bufferName + "]";
    }
}
