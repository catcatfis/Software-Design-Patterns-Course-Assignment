package b;
public class Client {
    public static void main(String[] args) {
        // 使用柱状图工厂创建柱状图
        System.out.println("工厂方法模式创建图表 ");
        System.out.println();
        ChartFactory histogramFactory = new HistogramChartFactory();
        Chart histogram = histogramFactory.createChart();
        histogram.setTitle("年度销售统计");
        histogram.display();
        histogram.save("sales_report");
        System.out.println("图表类型: " + histogram.getChartType());
        System.out.println();
        
        // 使用饼状图工厂创建饼状图
        ChartFactory pieFactory = new PieChartFactory();
        Chart pie = pieFactory.createChart();
        pie.setTitle("市场份额分布");
        pie.display();
        pie.save("market_share");
        System.out.println("图表类型: " + pie.getChartType());
        System.out.println();
        
        // 使用折线图工厂创建折线图
        ChartFactory lineFactory = new LineChartFactory();
        Chart line = lineFactory.createChart();
        line.setTitle("月度趋势分析");
        line.display();
        line.save("monthly_trend");
        System.out.println("图表类型: " + line.getChartType());
        System.out.println();

    }
}
