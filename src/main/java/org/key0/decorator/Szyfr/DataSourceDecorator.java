package org.key0.decorator.Szyfr;

public abstract class DataSourceDecorator implements DataSource {
    protected final DataSource wrapper;

    public DataSourceDecorator(DataSource source) {
        this.wrapper = source;
    }

    @Override
    public void writeData(String data) {
        wrapper.writeData(data);
    }

    @Override
    public String readData() {
        return wrapper.readData();
    }

    @Override
    public String getSourceInfo() {
        return wrapper.getSourceInfo();
    }
}
