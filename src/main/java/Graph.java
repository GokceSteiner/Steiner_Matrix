public class Graph
{

    protected int[][] adjMatrix;
    protected String[] knoten;
    protected int anzahlKnoten;

    public Graph(int anzahlKnoten)
    {
        setAnzahlKnoten(anzahlKnoten);
        setAdjMatrix(new int[anzahlKnoten][anzahlKnoten]);
        setKnoten(new String[anzahlKnoten]);
        for(int i=0; i<anzahlKnoten;i++)
        {
            knoten[i] = String.valueOf(i);
        }
    }

    public Graph(int[][] adjMatrix, String[] knoten, int anzahlKnoten) // für test ohne csv Datei
    {
        setAnzahlKnoten(knoten.length);
        setAdjMatrix(new int[anzahlKnoten][anzahlKnoten]);
        setKnoten(new String[anzahlKnoten]);
        for(int i=0; i<anzahlKnoten;i++)
        {
            knoten[i] = String.valueOf(i);
        }

        for(int i=0; i<anzahlKnoten;i++)
        {
            for(int j =0; j<anzahlKnoten;j++)
            {
                this.adjMatrix[i][j] = adjMatrix[i][j];
            }
        }
    }


    public int[][] getAdjMatrix()
    {
        return adjMatrix;
    }

    public void setAdjMatrix(int[][] adjMatrix)
    {
        this.adjMatrix = adjMatrix;
    }

    public String[] getKnoten()
    {
        return knoten;
    }

    public void setKnoten(String[] knoten)
    {
        this.knoten = knoten;
    }

    public int getAnzahlKnoten()
    {
        return anzahlKnoten;
    }

    public void setAnzahlKnoten(int anzahlKnoten)
    {
        this.anzahlKnoten = anzahlKnoten;
    }



}
