package b;

public class LineChartFactory implements ChartFactory {
    @Override
    public Chart createChart() {
        return new LineChart();
    }
}
