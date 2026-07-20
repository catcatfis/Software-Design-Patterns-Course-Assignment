package b;
public class HistogramChartFactory implements ChartFactory {
    @Override
    public Chart createChart() {
        return new HistogramChart();
    }
}
