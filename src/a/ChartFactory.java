package a;

/**
 * 图表工厂类 - 简单工厂模式实现
 * 根据参数创建不同类型的图表对象
 */
public class ChartFactory {
    
    /**
     * 根据图表类型名称创建图表对象
     * @param type 图表类型名称（"直方图", "饼图", "折线图"）
     * @return 创建的图表对象，如果类型不支持则返回null
     */
    public static Chart getChart(String type) {
        Chart chart = null;
        
        if (type == null) {
            return null;
        }
        
        switch (type.toLowerCase()) {
            case "histogram":
            case "histogramchart":
            case "直方图":
                chart = new HistogramChart();
                break;
            case "pie":
            case "piechart":
            case "饼图":
                chart = new PieChart();
                break;
            case "line":
            case "linechart":
            case "折线图":
                chart = new LineChart();
                break;
            default:
                System.out.println("不支持的图表类型: " + type);
                break;
        }
        
        return chart;
    }
    
    /**
     * 根据图表类型名称和标题创建图表对象
     * @param type 图表类型名称（"直方图", "饼图", "折线图"）
     * @param title 图表标题
     * @return 创建的图表对象，如果类型不支持则返回null
     */
    public static Chart getChart(String type, String title) {
        Chart chart = getChart(type);
        if (chart != null) {
            chart.setTitle(title);
        }
        return chart;
    }
}