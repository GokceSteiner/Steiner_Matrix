import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GraphAnalyseTest
{
    @Test
    public void testBerechneAlles()
    {
        try {
            GraphAnalyse g = new GraphAnalyse("matrix.csv");

            System.out.println("=== Adjazenzmatrix ===");
            g.printAdjMatrix();

            System.out.println("\n=== Distanzmatrix ===");
            g.printDistanzen();

            System.out.println("\n=== Exzenterität ===");
            g.berechneExzentrizitaeten();

            System.out.println("\n=== Radius ===");
            g.berechneRadius();


        }
        catch (GraphException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

    }

    @Test
    public void testBerechneRadius()
    {
        try {
            GraphAnalyse g = new GraphAnalyse("matrix.csv");

            System.out.println("\n=== Distanzmatrix ===");
            g.printDistanzen();

            System.out.println("\n=== Radius ===");
            g.berechneRadius();


        }
        catch (GraphException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

    @Test
    public void testBerechneExenteritaet()
    {
        try {
            GraphAnalyse g = new GraphAnalyse("matrix.csv");

            System.out.println("\n=== Distanzmatrix ===");
            g.printDistanzen();

            System.out.println("\n=== Exzentrizitat ===");
            g.berechneExzentrizitaeten();
            g.printExzentrizitaeten();


        }
        catch (GraphException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

    @Test
    public void testBerechneDurchmesser()
    {
        try {
            GraphAnalyse g = new GraphAnalyse("matrix.csv");

            System.out.println("\n=== Distanzmatrix ===");
            g.printDistanzen();

            System.out.println("\n=== Exzentrizitat ===");
            g.berechneExzentrizitaeten();
            g.printExzentrizitaeten();
            assertEquals(3,g.berechneDurchmesser());



        }
        catch (GraphException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

    @Test
    public void testBerechneZentrum()
    {
        try {
            GraphAnalyse g = new GraphAnalyse("matrix.csv");

            System.out.println("\n=== Distanzmatrix ===");
            g.printDistanzen();
            g.printRadius();

            System.out.println("\n=== Zentrum ===");
            g.printZentrum();



        }
        catch (GraphException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

    @Test
    public void testBerechneKomponente()
    {
        try {
            GraphAnalyse g = new GraphAnalyse("matrix.csv");

            System.out.println("\n=== Distanzmatrix ===");
            g.printDistanzen();
            g.printRadius();

            System.out.println("\n=== Komponnete ===");
            System.out.println(g.berechneKomponenten());



        }
        catch (GraphException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

    @Test
    public void testArtikulation()
    {
        try {
            GraphAnalyse g = new GraphAnalyse("matrix.csv");

            System.out.println("\n=== Adjazentmatrix ===");
            g.printAdjMatrix();

            System.out.println("\n=== Distanzmatrix ===");
            g.printDistanzen();

            System.out.println("\n=== Artikulation ===");
            g.printArtikulation();



        }
        catch (GraphException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

    @Test
    public void testBruecke()
    {
        try {
            GraphAnalyse g = new GraphAnalyse("matrix.csv");

            System.out.println("\n=== Adjazentmatrix ===");
            g.printAdjMatrix();

            System.out.println("\n=== Distanzmatrix ===");
            g.printDistanzen();

            System.out.println("\n=== Brücken ===");
            g.printBruecken();



        }
        catch (GraphException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

}