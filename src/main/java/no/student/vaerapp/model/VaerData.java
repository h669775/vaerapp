package no.student.vaerapp.model;

/**
 * Modellklasse som representerer værdata for en by.
 * Inneholder felter hentet fra OpenWeatherMap sitt API-svar.
 */
public class VaerData {

    /** Navnet på byen */
    private String by;

    /** Landet byen ligger i (f.eks. "NO") */
    private String land;

    /** Temperatur i Celsius */
    private double temperatur;

    /** Beskrivelse av værforholdene (f.eks. "lettskyet") */
    private String beskrivelse;

    /** Fuktighet i prosent */
    private int fuktighet;

    /** Vindhastighet i meter per sekund */
    private double vindhastighet;

    /** Ikon-kode fra OpenWeatherMap for visning av værikon */
    private String ikonKode;

    /**
     * Tom konstruktør – brukes av Spring og ved manuell oppretting.
     */
    public VaerData() {}

    /**
     * Konstruktør med alle felt.
     *
     * @param by            Bynavnet
     * @param land          Landkode
     * @param temperatur    Temperatur i Celsius
     * @param beskrivelse   Tekstlig værbeskrivelse
     * @param fuktighet     Fuktighet i prosent
     * @param vindhastighet Vindhastighet i m/s
     * @param ikonKode      Ikon-kode fra OpenWeatherMap
     */
    public VaerData(String by, String land, double temperatur, String beskrivelse,
                    int fuktighet, double vindhastighet, String ikonKode) {
        this.by = by;
        this.land = land;
        this.temperatur = temperatur;
        this.beskrivelse = beskrivelse;
        this.fuktighet = fuktighet;
        this.vindhastighet = vindhastighet;
        this.ikonKode = ikonKode;
    }

    public String getBy() { return by; }
    public void setBy(String by) { this.by = by; }

    public String getLand() { return land; }
    public void setLand(String land) { this.land = land; }

    public double getTemperatur() { return temperatur; }
    public void setTemperatur(double temperatur) { this.temperatur = temperatur; }

    public String getBeskrivelse() { return beskrivelse; }
    public void setBeskrivelse(String beskrivelse) { this.beskrivelse = beskrivelse; }

    public int getFuktighet() { return fuktighet; }
    public void setFuktighet(int fuktighet) { this.fuktighet = fuktighet; }

    public double getVindhastighet() { return vindhastighet; }
    public void setVindhastighet(double vindhastighet) { this.vindhastighet = vindhastighet; }

    public String getIkonKode() { return ikonKode; }
    public void setIkonKode(String ikonKode) { this.ikonKode = ikonKode; }

    @Override
    public String toString() {
        return "VaerData{by='" + by + "', temperatur=" + temperatur + ", beskrivelse='" + beskrivelse + "'}";
    }
}