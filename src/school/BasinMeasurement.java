package school;

import java.util.ArrayList;

/**
 * Represents rainfall data for one basin in one day.
 * It contains measurements from multiple stations.
 * 
 */
public class BasinMeasurement {
    
    private ArrayList<RainfallRecord> records;
    private String date; //nebo private LocalDate date;
    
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
        
    }

}
