import javax.swing.*;
import java.awt.*;


public class GraphPanel extends JPanel
{
    private GraphAnalyse graph;

    public GraphPanel(GraphAnalyse graph)
    {
        this.graph = graph;
    }

    @Override
    protected  void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        int n = graph.getAnzahlKnoten();

        int[] x = new int[n];
        int[] y = new int[n];

        //Knoten im Kreis anordnen

        int radius = 200;
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;

        for(int i=0;i<n;i++)
        {
            x[i] = (int) (cx + radius * Math.cos(2 * Math.PI * i / n));
            y[i] = (int) (cy + radius * Math.sin(2 * Math.PI * i / n));
        }

        //Kante zeichnen
        g.setColor(Color.BLACK);
        for(int i=0; i<n ; i++)
        {
            for(int j=0; j<n; j++)
            {
                if(graph.getAdjMatrix()[i][j] != 0)
                {
                    g.drawLine(x[i], y[i], x[j], y[j]);
                }
            }
        }


        //Knoten Zeichnen

        for(int i =0; i<n ; i++ )
        {
            g.setColor(Color.PINK);
            g.fillOval(x[i] -15, y[i]-15,30,30);
            g.setColor(Color.WHITE);
            g.drawString(graph.getKnoten()[i], x[i]-5,y[i]+5);
        }

        //Brücken rot zeichnen
        int[][] bruecken = graph.berechneBruecken();
        for(int i=0; i<n;i++)
        {
            for(int j=0; j<n; j++)
            {
                if(graph.getAdjMatrix()[i][j] != 0)
                {
                    boolean istBruecke = false;
                    for (int[] b : bruecken)
                    {
                        if ((b[0] == i) && (b[1] == j) || (b[0] == j) && (b[1] == i))
                        {
                            istBruecke = true;
                        }
                    }

                    g.setColor(istBruecke ? Color.GREEN : Color.BLACK);
                    g.drawLine(x[i], y[i], x[j], y[j]);
                }
            }
        }

        //Artikulationen orange, normale knoten pink

        int[] art = graph.berechneArtikulation();

        for(int i=0; i<n; i++)
        {
            boolean istArtikulaiton = false;

            for(int a : art)
            {
                if(a == i)
                {
                    istArtikulaiton = true;
                }
            }

            g.setColor(istArtikulaiton ? Color.ORANGE : Color.PINK);
            g.fillOval(x[i] -15, y[i] -15, 30, 30);
            g.setColor(Color.WHITE);
            g.drawString(graph.getKnoten()[i], x[i] -5, y[i]+5);
        }








    }

}
