package b;

public class PieChartFactory implements ChartFactory {
    @Override
    public Chart createChart() {
        return new PieChart();
    }
}
