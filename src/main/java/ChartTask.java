import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;

class ChartTask
{
    public static void createEconomyChart(List<Country> countries, String outputFilePath) throws IOException {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        countries.stream()
                .sorted(Comparator.comparingDouble(Country::getEconomyLevel).reversed())
                .forEach(country -> dataset.addValue(
                        country.getEconomyLevel(),
                        "Economy (GDP per Capita)",
                        country.getCountryName()
                ));

        JFreeChart barChart = ChartFactory.createBarChart(
                "Уровень экономики по странам",
                "Страна",
                "Показатель экономики (GDP)",
                dataset,
                PlotOrientation.HORIZONTAL,
                false,
                true,
                false
        );

        int width = 1000;
        int height = Math.max(600, countries.size() * 25);
        ChartUtils.saveChartAsPNG(new File("C:\\Users\\Ale\\Desktop"), barChart, width, height);
    }
}
