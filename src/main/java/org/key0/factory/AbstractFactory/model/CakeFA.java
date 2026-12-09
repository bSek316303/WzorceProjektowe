package org.key0.factory.AbstractFactory.model;

import org.key0.factory.AbstractFactory.flavor.Flavor;
import org.key0.factory.AbstractFactory.frosting.Frosting;

public abstract class CakeFA {
    private String name;
    private Flavor flavor;
    private int layers;
    private Frosting frosting;
    private boolean isBaked;
    private int slicesRemaining;

    public CakeFA() {
        this.layers = 1;
        this.isBaked = false;
        this.slicesRemaining = layers * 8;
    }

    public CakeFA(String name, Flavor flavor, int layers, Frosting frosting) {
        this.name = name;
        this.flavor = flavor;
        this.layers = layers;
        this.frosting = frosting;
        this.isBaked = false;
        this.slicesRemaining = layers * 8;
    }

    public abstract void prepare();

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

    public void decorate() {
        System.out.println("Dekorowanie kremem: " + frosting);
    }

    public void box() {
        System.out.println("Pakowanie ciasta do pudełka cukierniczego");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    protected void setFlavor(Flavor flavor) {
        this.flavor = flavor;
    }

    protected void setLayers(int layers) {
        this.layers = layers;
        this.slicesRemaining = layers * 8;
    }

    protected void setFrosting(Frosting frosting) {
        this.frosting = frosting;
    }

    @Override
    public String toString() {
        String status = isBaked ? "baked" : "unbaked";
        return String.format(
                "%s (%s cake, %d layer(s), %s frosting) - %s, %d slices left",
                name, flavor, layers, frosting, status, slicesRemaining
        );
    }
}
