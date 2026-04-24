## Srážky
Meteorologická a klimatologická měření probíhají v síti 802 stanic ČHMÚ (stav v červnu 2011). V těchto
stanicích jsou mimo jiné měřeny hodinové srážky. Předpokládejme uchování hodinových srážek za jeden
den pro srážkoměrné stanice jednoho povodí ve formátovaném textovém souboru (hodnoty jsou odděleny
mezerami).

### Formát souborů
Na prvním řádku souboru je datum, ke kterému se data vztahují ve tvaru: Datum: X. X. XXXX

Na dalším řádku je název povodí, ke kterému se data vztahují ve tvaru: Povodí: Název_povodí

V souboru dále následuje záhlaví dat a poté vlastní data z jednotlivých srážkoměrných stanic.
Data z jedné srážkoměrné stanice jsou na jednom řádku souboru. A to v pořadí: název stanice, nadmořská výška stanice, hodnoty hodinových srážkových úhrnů za
24 hodin v daném dni.

### Ukázka souboru
Datum: 30. 5. 2018     
Povodí: Morava

Stanice m n.m. 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24     
Bojkovice 302,5 0 0 0 0 0 0 0 0,1 0 0 0 0 0 0 0 0 0 0,4 0 0 0 0 0 0     
Dubicko 275 0 0 0 0 0,1 0,1 0 0 0 0 0 0 0 0 0 0,9 0 0 0 0 0 0 0 0     
Hanušovice 432 0 0 0 1,7 0 0 0 0 0 0 0 0 0 0 0 0,3 0 0 0 0 0 0 0 0     
Holešov 222 0 0 0 0 0,1 0,1 0,1 0 0 0 0 0 0 0 0 0 4 0,4 0,1 0 0 0 0 0

1. Třída Station reprezentuje jednu meteorologickou stanici - doplnění existující třídy
2. Třída RainfallRecord reprezentuje hodinová měření srážek pro jednu stanici za jeden den - vytvoření nové třídy
3. Třída BasinMeasurement reprezentuje měření srážek pro jedno povodí v jednom dni - práce s konteinerovou třídou, načtení dat ze souboru, třídění
