import javax.swing.*;
import java.awt.*;

public class GraphGUI extends JFrame
{
    public GraphGUI(GraphAnalyse graph)
    {
        setTitle("Graph Analyse");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //links Text
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(300, 600));
        add(scrollPane, BorderLayout.LINE_START);

        // rechts: Graph
        GraphPanel panel = new GraphPanel(graph);
        add(panel, BorderLayout.CENTER);

        //Ergebnisse berechnen und anzeigen

        StringBuilder sb = new StringBuilder();

        sb.append("=== Exzentrizitäten ===\n");
        int[] exz = graph.berechneExzentrizitaeten();
        for (int i=0; i<graph.anzahlKnoten;i++)
        {
            sb.append("ex(" + graph.getKnoten()[i] + ") = " + exz[i] + "\n");
        }

        sb.append("\n=== Radius ===\n");
        sb.append("rad = " + graph.berechneRadius() + "\n");

        sb.append("\n === Durchmesser === \n");
        sb.append("durchmesser = "+ graph.berechneDurchmesser() + "\n");

        sb.append("\n === Zentrum === \n");
        int[] zentrum = graph.berechneZentrum();
        for(int i=0; i< zentrum.length;i++)
        {
            sb.append("Knoten " + graph.getKnoten()[zentrum[i]] + "\n");
        }

        sb.append("\n === Artikulationen === \n");
        int[] art = graph.berechneArtikulation();

        for(int i =0; i< art.length;i++)
        {
            sb.append("Knoten " + graph.getKnoten()[art[i]] + "\n");
        }

        sb.append("\n === Brücken === \n");
        int[][] bruecken = graph.berechneBruecken();

        for(int i=0; i< bruecken.length;i++)
        {
            sb.append("Kanten " + graph.getKnoten()[bruecken[i][0]] + " - " + graph.getKnoten()[bruecken[i][1]] + "\n");
        }


        textArea.setText(sb.toString());
        setVisible(true);
    }

    public static void main(String[] args) throws GraphException
    {
        GraphAnalyse g = new GraphAnalyse("matrix.csv");
        new GraphGUI(g);
    }
}
