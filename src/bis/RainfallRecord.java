package bis;

/* Vytvořte třídu RainfallRecord, která bude uchovávat stanici a 24 hodinových hodnot srážek. 
   Přidejte metody pro výpočet denního úhrnu (množství srážek za celý den, 
   maximální hodinové srážky a hodiny, ve které maximum nastalo.
*/

/**
 * Represents rainfall measurements for one station during one day
 * 
 */
public class RainfallRecord implements Comparable<RainfallRecord> {
    private Station station;
    private double[] rainfalls;
    
    public RainfallRecord(Station station, double[] rainfalls) {
        this.station = new Station(station.getName(), station.getAltitude());
        this.rainfalls = rainfalls.clone();
    }
    
    public double getDailyRainfall() {
        double dailyRainfall = 0;
        for (int i = 0; i < rainfalls.length; i++) {
            dailyRainfall += rainfalls[i];
        }
        return dailyRainfall;
    }
    
    public double getMaxRainfall() {
        return rainfalls[getMaxRainfallHour()-1];
    }
    
    public int getMaxRainfallHour() {   // bere prvni vyskyt
        double maxRainfall = 0;
        int maxRainfallHour = 1;
        for (int i = 0; i < rainfalls.length; i++) {
            if (rainfalls[i] > maxRainfall) {
                maxRainfall = rainfalls[i];
                maxRainfallHour = i+1;
            }
        }
        return maxRainfallHour;
    }

    public String getStationString() {
        return station.toString();
    }

    @Override
    public int compareTo(RainfallRecord r) {   // Double.compare()
        double comparison = r.getDailyRainfall() - this.getDailyRainfall();
        if (comparison > 0) return 1;
        else if (comparison < 0) return -1;
        else return 0;
    }
}
