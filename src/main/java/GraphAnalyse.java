import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GraphAnalyse extends Graph
{
    public GraphAnalyse(int anzahlKnoten)
    {
        super(anzahlKnoten);
    }

    public GraphAnalyse(int[][] adjMatrix, String[] knoten, int anzahlKnoten)
    {
        super(adjMatrix, knoten, anzahlKnoten);
    }

    public GraphAnalyse(String dateiname) throws GraphException // eine Matrix erstellen!!
    {
        super(0);

        FileReader fr;
        BufferedReader br;
        String zeile;
        ArrayList<String> zeilen = new ArrayList<>();

        try
        {
            fr = new FileReader(dateiname);
            br = new BufferedReader(fr);

            zeile = br.readLine();
            while(zeile!= null)
            {
                zeile = zeile.trim();
                if(!zeile.isEmpty())
                {
                    zeilen.add(zeile);
                }
                zeile = br.readLine();
            }
            br.close();
            fr.close();
        } catch (FileNotFoundException e)
        {
            throw new GraphException("Fehler: Datei ist nicht gefunden");
        } catch (IOException e)
        {
            throw new GraphException("Fehler: Datei kann nicht gelesen werden!");
        }
        if (zeilen.isEmpty())
        {
            throw new GraphException("Fehler: Datei ist leer!");
        }

        try
        {
            String sep;

            if(zeilen.get(0).contains(";"))
            {
                sep= ";";
            }
            else if(zeilen.get(0).contains(","))
            {
                sep = ","; // ich kann eine Exception thhhhrow machen
            }
            else
            {
                throw new GraphException("Fehler: kein gültiges Trennzeichen (;  oder ,) gefunden!");
            }

            int n = zeilen.size();
            setAnzahlKnoten(n);
            setKnoten(new String[n]);
            setAdjMatrix(new int[n][n]);

            for(int i=0; i<n;i++)
            {
                knoten[i] = String.valueOf(i);
            }

            for(int i=0; i<n;i++) // i welche zeile
            {
                String[] teile = zeilen.get(i).split(sep);

                if (teile.length != n)
                {
                    throw new GraphException("Fehler: ungültige Datenzeile in Zeile " + (i + 1) + "!");
                }

                for(int j=0;j<n;j++) // j welche Spalte
                {
                    adjMatrix[i][j] = Integer.parseInt(teile[j].trim());
                }
            }
        } catch (IndexOutOfBoundsException e)
        {
            throw new GraphException("Fehler: ungültige Datenzeile!");
        } catch (NumberFormatException e)
        {
            throw new GraphException("Fehler: keine Zahl in der Matrix!");
        }


    }



    public int[][] berechneDistanzen()
    {
        final int INF = -1; // -1 bedeutet "noch kein Weg gefunden"
        int n = anzahlKnoten;

        //initialisierung -- 1er aus Adjazentmatrix übernehmen 0er werden infinitiv

        int[][] dist = new int[n][n];
        for(int i=0; i<n; i++)
        {
            for(int j=0;j<n; j++)
            {
                if(i==j)
                {
                    dist[i][j] = 0;   //Hauptdiagonale = 0
                }

                else
                    if( adjMatrix[i][j] != 0)
                    {
                        dist[i][j] = 1; //direkte Verbindung =1
                    }
                    else
                    {
                        dist[i][j] = INF;
                    }
            }
        }
        //Schritt 2: A^k berechnen und Distanzen eintragen
        // aktMatrix = aktuelle Potenz der Adjazenzmatrix (A^k)

        int[][] aktMatrix = new int[n][n];
        for(int i =0; i<n;i++)
        {
            for(int j =0; j<n; j++)
            {
                aktMatrix[i][j] = adjMatrix[i][j]; // startet mit A^1
            }
        }

        /*System.out.println("\nA^1:");*/

        /*for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", aktMatrix[i][j]);
            }
            System.out.println();
        }*/

        for(int k=2; k<n; k++) //  A^k berechnen: aktMAtrix = aktMAtrix*adjMatrix
        {
            int[][] naechsteMatrix = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int m = 0; m < n; m++) {
                        naechsteMatrix[i][j] += aktMatrix[i][m] * adjMatrix[m][j];
                    }
                }
            }

            aktMatrix = naechsteMatrix;

            /*System.out.println("\nA^" + k + ":");

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.printf("%4d", aktMatrix[i][j]);
                }
                System.out.println();
            }*/

            // Schritt 3: Für alle Einträge in A^k mit Wert != 0
            // und dij = ∞ → Distanz k eintragen

            boolean alleGefunden = true;
            for(int i=0;i<n;i++)
            {
                for(int j=0; j<n;j++)
                {
                    if((i!=j) && dist[i][j] == INF)
                    {
                        if(aktMatrix[i][j] != 0)
                        {
                            dist[i][j] = k; //Distanz k gefunden
                        }
                        else
                        {
                            alleGefunden = false;
                        }
                    }
                }
            }

            // Schritt 5: Abbruchbedingung
            // Stopp wenn alle Distanzen gefunden oder k = n erreicht

            if (alleGefunden) {
                break;
            }
        }

        return dist;
    }

    // Schritt 2: Exzentrizitaeten berechnen
    // ex(v) = Maximum der Zeile v in der Distanzmatrix

    public int[] berechneExzentrizitaeten()
    {
        int[][] dist = berechneDistanzen();
        int[] exzentrizitaet = new int[anzahlKnoten];


        for (int i = 0; i < anzahlKnoten; i++)
        {
            int max = 0;
            for (int j = 0; j < anzahlKnoten; j++)
            {
                if ((dist[i][j] != -1) && (dist[i][j] > max))
                {
                    max = dist[i][j];
                }
            }

            exzentrizitaet[i] = max;
        }

        return exzentrizitaet;
    }

    public int berechneRadius()
    {
        int[] exz = berechneExzentrizitaeten();
        int min = exz[0];

        for (int i = 0; i < anzahlKnoten; i++)
        {
            if ((exz[i] != -1) && (exz[i]< min))
                {
                    min = exz[i];
                }
        }
        return min;
    }

    public int berechneDurchmesser()
    {
        int[] exzentetrizitat = berechneExzentrizitaeten();
        int max = -1111;

        for(int i=0; i<exzentetrizitat.length;i++)
        {
            if(exzentetrizitat[i]>max)
            {
                max = exzentetrizitat[i];
            }
        }
        return max;
    }

    public int[]  berechneZentrum()
    {
        int[] exz = berechneExzentrizitaeten();
        int rad = berechneRadius();
        ArrayList<Integer> zentrum = new ArrayList<>();


        for(int i=0; i<anzahlKnoten;i++)
        {
            if(exz[i] == rad)
            {
                zentrum.add(i);
            }
        }

        int[] erg = new int[zentrum.size()];
        for(int i=0; i< zentrum.size();i++)
        {
            erg[i] = zentrum.get(i);
        }
        return erg;
    }

    public int berechneKomponenten()
    {
        boolean[] besucht = new boolean[anzahlKnoten];
        int anzahlKomponenten = 0;

        for(int i=0; i<anzahlKnoten;i++)
        {
            if(!besucht[i]) // wenn Knoten i noch nicht besucht
            {
                anzahlKomponenten++;
                bfs(i,besucht);
            }
        }

        return anzahlKomponenten;
    }

    private void bfs(int start, boolean[] besucht)
    {
        ArrayList<Integer> schlange = new ArrayList<>();
        schlange.add(start);
        besucht[start] = true;

        while (!schlange.isEmpty())
        {
            int aktknoten = schlange.remove(0);

            // hier: alle Nachbarn von aktknoten anschauen

            for (int j = 0; j < anzahlKnoten; j++)
            {
                if (adjMatrix[aktknoten][j] != 0 && !besucht[j])
                {
                    besucht[j] = true;
                    schlange.add(j);
                }
            }
        }
    }

    private void bfsOhneKante(int start, boolean[] besucht, int von, int bis)
    {
        ArrayList<Integer> schlange = new ArrayList<>();
        schlange.add(start);
        besucht[start] = true;

        while(!schlange.isEmpty())
        {
            int aktknoten = schlange.remove(0);

            for(int j=0; j<anzahlKnoten;j++)
            {
                if(adjMatrix[aktknoten][j] != 0 && !besucht[j])
                {
                    if (!(aktknoten == von && j == bis) && !(aktknoten == bis && j == von))
                    {
                        besucht[j] = true;
                        schlange.add(j);
                    }

                }
            }
        }
    }

    public int[] berechneArtikulation()
    {
        int komponenten = berechneKomponenten();
        ArrayList<Integer> artikulation = new ArrayList<>();

        for(int i=0; i<anzahlKnoten;i++)
        {
          if(berechneKomponenteOhne(i) > komponenten )
          {
              artikulation.add(i);
          }
        }

        int[] erg = new int[artikulation.size()];
        for(int i=0; i< artikulation.size(); i++)
        {
            erg[i] = artikulation.get(i);
        }

        return erg;
    }

    public int berechneKomponenteOhne(int ohneKnoten) //um Komponente nach der Entfernung eines Knotens zu rechnen
    {
        boolean[] besucht = new boolean[anzahlKnoten];
        int anzahlKomponenten = 0;

        besucht[ohneKnoten] = true; // Knoten als schon besucht markieren, das Code ignoriert es

        for(int i=0; i<anzahlKnoten;i++)
        {
            if(!besucht[i]) // wenn Knoten i noch nicht besucht
            {
                anzahlKomponenten++;
                bfs(i, besucht);
            }
        }

        return anzahlKomponenten;
    }

    public int berechneKomponenteOhneKante(int von, int bis)
    {
        boolean[] besucht = new boolean[anzahlKnoten];
        int anzahlKomponenten = 0;

        for (int i=0; i<anzahlKnoten;i++)
        {
            if(!besucht[i])
            {
                anzahlKomponenten++;
                bfsOhneKante(i,besucht, von, bis);

            }
        }
        return anzahlKomponenten;
    }

   public int[][] berechneBruecken() // weil Kante zwischen zwei Knoten sind, muss die Methode zwei Knoten zurück geben, wie brauchen neue bfs Methode für die Entfernung der Kanten!!!!
    {
        int komponenten = berechneKomponenten();
        ArrayList<int[]> bruecke = new ArrayList<>();

        for(int i=0; i<anzahlKnoten; i++)
        {
            for(int j=i+1; j<anzahlKnoten; j++)
            {
                if(adjMatrix[i][j] != 0) // wenn eine KAnte existiert
                {
                    if(berechneKomponenteOhneKante(i,j)>komponenten) // eine Brücke ist!!!
                    {
                        bruecke.add(new int[]{i,j});
                    }
                }

            }
        }

        int[][] erg = new int[bruecke.size()][2]; ///kodun bu kismini tam anlamadim, neden niye
        for (int i = 0; i < bruecke.size(); i++)
        {
            erg[i] = bruecke.get(i);
        }
        return erg;
    }



    //----------------------------------
    //--------Print Methoden------------
    //----------------------------------


    public void printAdjMatrix() {

        System.out.print("     ");
        for (int j = 0; j < anzahlKnoten; j++) {
            System.out.printf("%4s", knoten[j]);
        }
        System.out.println();
        System.out.print("     ");
        for (int j = 0; j < anzahlKnoten; j++) System.out.print("----");
        System.out.println();

        for (int i = 0; i < anzahlKnoten; i++) {
            System.out.printf("%3s |", knoten[i]);
            for (int j = 0; j < anzahlKnoten; j++) {
                System.out.printf("%4d", adjMatrix[i][j]);
            }
            System.out.println();
        }
    }

    public void printDistanzen() {
        final int INF = Integer.MAX_VALUE / 2; // Wenn du diese Zeile löschst: Fehler INF cannot be resolved
        int[][] dist = berechneDistanzen();
        System.out.println("\n=== Distanzmatrix ===");
        System.out.print("     ");
        for (int j = 0; j < anzahlKnoten; j++) {
            System.out.printf("%4s", knoten[j]);
        }
        System.out.println();
        System.out.print("     ");
        for (int j = 0; j < anzahlKnoten; j++) System.out.print("----");
        System.out.println();
        for (int i = 0; i < anzahlKnoten; i++) {
            System.out.printf("%3s |", knoten[i]);
            for (int j = 0; j < anzahlKnoten; j++) {
                if (dist[i][j] >= INF)
                    System.out.printf("%4s", "∞");
                else
                    System.out.printf("%4d", dist[i][j]);
            }
            System.out.println();
        }
    }

    public void printRadius()
    {
        int radius = berechneRadius();

            System.out.println("radius (" + radius + ")");

    }

    public void printExzentrizitaeten()
    {
        int[] exz = berechneExzentrizitaeten();

        for(int i = 0; i<exz.length;i++)
        {
            System.out.println("ex(" + knoten[i] +") = " + exz[i]);
        }
    }

    public void printZentrum()
    {
        int[] zentrum = berechneZentrum();

        for(int i = 0; i<zentrum.length;i++)
        {
            System.out.println("Zentrum: Knoten" + knoten[zentrum[i]]);
        }
    }

    public void printArtikulation()
    {
        int[] art = berechneArtikulation();

        for(int i = 0; i<art.length;i++)
        {
            System.out.println("Artukulation: Knote " + art[i]);
        }
    }

    public void printBruecken()
    {
        int[][] bruecken = berechneBruecken();

        for (int i = 0; i < bruecken.length; i++)
        {
            System.out.println("Brücke: " + knoten[bruecken[i][0]] + " - " + knoten[bruecken[i][1]]);
        }
    }
}
