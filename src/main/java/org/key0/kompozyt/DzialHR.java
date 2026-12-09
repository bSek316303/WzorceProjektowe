package org.key0.kompozyt;

public class DzialHR {
    private ElementOrganizacji calaFirma;

    public DzialHR(ElementOrganizacji calaFirma) {
        this.calaFirma = calaFirma;
    }

    public void drukujRaport() {
        calaFirma.wyswietlStrukture("");
    }
}