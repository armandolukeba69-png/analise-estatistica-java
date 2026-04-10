import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.statistics.HistogramDataset;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class App {

    public static void main(String[] args) {

        // Dados simulados
        double[] notas = {15, 18, 12, 14, 17, 16, 19, 11};

        // Estatísticas
        DescriptiveStatistics stats = new DescriptiveStatistics();
        for (double nota : notas) {
            stats.addValue(nota);
        }

        double media = stats.getMean();
        double mediana = stats.getPercentile(50);
        double moda = calcularModa(notas);
        double desvioPadrao = stats.getStandardDeviation();
        double variancia = stats.getVariance();

        // Console
        System.out.println("Média: " + media);
        System.out.println("Mediana: " + mediana);
        System.out.println("Moda: " + moda);
        System.out.println("Desvio Padrão: " + desvioPadrao);
        System.out.println("Variância: " + variancia);

        // Interface gráfica
        JFrame frame = new JFrame("Análise Estatística de Notas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Gráfico
        ChartPanel chartPanel = new ChartPanel(criarGraficoHistograma(notas));
        frame.add(chartPanel, BorderLayout.CENTER);

        // Texto com resultados
        JLabel label = new JLabel(
                String.format("Média: %.2f | Mediana: %.2f | Desvio: %.2f",
                        media, mediana, desvioPadrao),
                SwingConstants.CENTER
        );
        frame.add(label, BorderLayout.SOUTH);

        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Moda
    public static double calcularModa(double[] dados) {
        Map<Double, Integer> freq = new HashMap<>();

        for (double v : dados) {
            freq.put(v, freq.getOrDefault(v, 0) + 1);
        }

        double moda = Double.NaN;
        int max = 0;

        for (Map.Entry<Double, Integer> e : freq.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                moda = e.getKey();
            }
        }

        // Se todos aparecem 1 vez → sem moda
        if (max == 1) return Double.NaN;

        return moda;
    }

    // Histograma
    public static JFreeChart criarGraficoHistograma(double[] dados) {

        HistogramDataset dataset = new HistogramDataset();

        int bins = (int) Math.sqrt(dados.length); // melhor escolha
        dataset.addSeries("Notas", dados, bins);

        return ChartFactory.createHistogram(
                "Distribuição das Notas",
                "Notas",
                "Frequência",
                dataset
        );
    }
}