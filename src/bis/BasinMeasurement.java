package bis;

import java.util.ArrayList;
import java.io.*;
import java.util.Collections;

/**
 * Represents rainfall data for one basin in one day.
 * It contains measurements from multiple stations.
 * 
 */
public class BasinMeasurement {
    private ArrayList<RainfallRecord> records;
    private String date; //nebo private LocalDate date;
    
    public BasinMeasurement() {
        records = new ArrayList();
    }
    
    public void loadFromFile(String fileName) throws FileNotFoundException, IOException {
        int i = 0;
        String row;
        String[] parts;
        String[] rainfallsString = new String[24];
        double[] rainfalls = new double[24];
        try (BufferedReader fileReader = new BufferedReader(new FileReader(new File(fileName)))) {
            while ((row = fileReader.readLine()) != null) {
                i++;
                parts = row.split(" ");
                if (i >= 5) {
                    System.arraycopy(parts, 2, rainfallsString, 0, 24);
                    for (int j = 0; j < rainfallsString.length; j++) {
                        rainfallsString[j] = rainfallsString[j].replace(",", ".");
                        rainfalls[j] = Double.parseDouble(rainfallsString[j]);
                    }
                    addRecord(new RainfallRecord(new Station(parts[0], Double.parseDouble(parts[1].replace(",", "."))), rainfalls));
                }
                else if (i == 1) {
                    date = parts[1] + " " + parts[2] + " " + parts[3];
                }
            }
        }
    }
    
    public void addRecord(RainfallRecord record) {
        records.add(record);
    }
    
    public double getTotalRainfall() {
        double totalRainfall = 0;
        for (RainfallRecord record : records) {
            totalRainfall += record.getDailyRainfall();
        }
        return totalRainfall;
    }
    
    public RainfallRecord findMaxDailyRainfall() {
        double maxDailyRainfall = 0;
        RainfallRecord maxRainfallRecord = null;
        for (RainfallRecord record : records) {
            if (record.getDailyRainfall() > maxDailyRainfall) {
                maxDailyRainfall = record.getDailyRainfall();
                maxRainfallRecord = record;
            }
        }
        return maxRainfallRecord;
    }
    
    public void sortByDailyRainfall() {
        Collections.sort(records);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(date);
        sb.append("\n");
        for (RainfallRecord record : records) {
            sb.append(record.getStationString());
            sb.append("\n");
        }
        return sb.toString();
    }
    
    //1. Doplňte konstruktor, který inicializuje seznam.

    //2. Implementujte metodu addRecord(RainfallRecord record)
    //přidá záznam do seznamu
    
    //3. Implementujte metodu loadFromFile(String fileName), která načte data ze souboru.
    //Soubor obsahuje:
    //- datum měření
    //- název povodí
    //- hlavičku
    //- jednotlivé stanice s nadmořskou výškou a 24 hodinovými hodnotami srážek
    //
    //Metoda má vytvořit objekty Station a RainfallRecord a uložit je do objektu BasinMeasurement.

    //4. Implementujte metodu getTotalRainfall()
    //vrátí celkový součet srážek ze všech stanic v povodi

    //5. Implementujte metodu findMaxDailyRainfall()
    //vrátí záznam (RainfallRecord), kde byl nejvyšší denní úhrn srážek

    public static void main(String[] args) {
        //1. Vytvořte objekt BasinMeasurement
        //2. Načtěte data ze souboru morava_rainfall_2018_05_30.txt v adresáři resources
        //3. Vypište celkové srážky v tomto povodí
        //4. Vypište stanici s nejvyšším denním úhrnem
        //5. Seřaďte seznam záznamů (ArrayList) podle denního úhrnu a vypište stanice v seřazeném pořadí
        
        // 1.
        BasinMeasurement b = new BasinMeasurement();
        
        // 2.
        String fileSeparator = System.getProperty("file.separator");
        String fileName = System.getProperty("user.dir") + fileSeparator + "resources" + fileSeparator + "morava_rainfall_2018_05_30.txt";
        try {
            b.loadFromFile(fileName);
            
            // 3.
            System.out.println(b.getTotalRainfall());
            System.out.println("");
        
            // 4.
            System.out.println(b.findMaxDailyRainfall().getStationString());
            System.out.println("");
        
            // 5.
            b.sortByDailyRainfall();
            System.out.println(b.toString());
        }
        catch (IOException e) {
            System.err.println("Nastala neocekavana chyba.");
        }
    }

}
