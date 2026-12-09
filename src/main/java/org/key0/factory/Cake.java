package org.key0.factory;

public abstract class Cake {
    private String name;
    private String flavor;
    private int layers;
    private String frosting;
    private boolean isBaked;
    private int slicesRemaining;

    public Cake(){
        this.flavor = "vanilla";
        this.layers = 1;
        this.frosting = "vanilla";
        this.isBaked = false;
        this.slicesRemaining = layers * 8;
    }

    public Cake(String name, String flavor, int layers, String frosting) {
        this.name = name;
        this.flavor = flavor;
        this.layers = layers;
        this.frosting = frosting;
        this.isBaked = false;
        this.slicesRemaining = layers * 8;
    }

    public void bake() {
        this.isBaked = true;
        System.out.println("Baking a " + flavor + " cake...");
    }

    public int sliceCake(int slices) {
        if (!isBaked) {
            throw new IllegalStateException("Bake the cake before slicing it.");
        }
        if (slices <= 0) {
            throw new IllegalArgumentException("Slice count must be positive.");
        }
        if (slices > slicesRemaining) {
            throw new IllegalArgumentException("Not enough slices remaining.");
        }

        slicesRemaining -= slices;
        return slices;
    }

    public int sliceCake() {
        return sliceCake(1);
    }

    public void prepare() {
        System.out.println("Przygotowywanie: " + name + " (piętra: " + layers + ")");
    }

    public void decorate() {
        System.out.println("Dekorowanie kremem: " + frosting);
    }

    public void box() {
        System.out.println("Pakowanie ciasta do pudełka cukierniczego");
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        String status = isBaked ? "baked" : "unbaked";
        return String.format(
                "%s cake (%d layer(s), %s frosting) - %s, %d slices left",
                flavor, layers, frosting, status, slicesRemaining
        );
    }
}
