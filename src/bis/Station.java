package bis;

public class Station {
    private String name;
    private double altitude;

    public Station(String name, double altitude) {
        this.name = name;
        assignAltitude(altitude);
    }

    private void assignAltitude(double altitude) {
        if (altitude < 0) throw new IllegalArgumentException("Nadmorska vyska nesmi byt zaporna.");
        else this.altitude = altitude;
    }
        public String getName() {
        return name;
    }

    public double getAltitude() {
        return altitude;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAltitude(double altitude) {
        assignAltitude(altitude);
    }

    @Override
    public String toString() {
        return name + "," + altitude + " m n.m.";
    }
}
