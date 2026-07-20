package a;

import a.XMLConfigRead;


/**
 * 图表库客户端测试类
 * 演示如何使用简单工厂模式创建和使用不同类型的图表
 */
public class Client {
    public static void main(String[] args) {
        System.out.println("=== 图表库简单工厂模式演示 ===\n");
        
        // 方法1: 创建带有默认标题的图表
        System.out.println("1. 创建带有默认标题的图表:");
        Chart histogram = ChartFactory.getChart("histogram");
        if (histogram != null) {
            histogram.display();
            histogram.save("sales_data");
        }
        
        Chart pie = ChartFactory.getChart("pie");
        if (pie != null) {
            pie.display();
            pie.save("market_share");
        }
        
        Chart line = ChartFactory.getChart("line");
        if (line != null) {
            line.display();
            line.save("trend_analysis");
        }
        
        System.out.println();
        
        // 方法2: 创建带有自定义标题的图表
        System.out.println("2. 创建带有自定义标题的图表:");
        Chart salesChart = ChartFactory.getChart("histogram", "2024 Sales Data");
        if (salesChart != null) {
            salesChart.display();
            salesChart.save("2024_sales");
        }
        
        Chart marketChart = ChartFactory.getChart("pie", "Market Share Distribution");
        if (marketChart != null) {
            marketChart.display();
            marketChart.save("market_distribution");
        }
        
        Chart trendChart = ChartFactory.getChart("line", "User Growth Trend");
        if (trendChart != null) {
            trendChart.display();
            trendChart.save("user_growth");
        }
        
        System.out.println();
        
        // 方法3: 演示可扩展性
        System.out.println("3. 可扩展性演示:");
        System.out.println("- 要添加新的图表类型（例如雷达图），只需在ChartFactory中添加新的case分支");
        System.out.println("- 无需修改客户端代码，遵循开闭原则");
        System.out.println("- 易于支持未来的图表类型");
        
        System.out.println();
        
        // 方法4: 基于XML配置的图表创建
        System.out.println("4. 基于XML配置的图表创建:");
        String configChartType = XMLConfigRead.getChartType();
        if (configChartType != null && !configChartType.trim().isEmpty()) {
            System.out.println("从config.xml读取的图表类型: " + configChartType);
            Chart configChart = ChartFactory.getChart(configChartType);
            if (configChart != null) {
                configChart.display();
                configChart.save("from_config");
            } else {
                System.out.println("警告: XML配置中的图表类型 '" + configChartType + "' 不被支持");
            }
        } else {
            System.out.println("警告: 无法从config.xml读取图表类型");
        }
    }
}