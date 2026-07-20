package b;

public class PieChart implements Chart {
    private String title = "Pie Chart";
    
    @Override
    public void display() {
        System.out.println("正在显示饼状图: " + title);
        System.out.println("绘制饼状图数据...");
    }
    
    @Override
    public void save(String filename) {
        System.out.println("正在将饼状图保存到文件: " + filename + ".pie");
    }
    
    @Override
    public void setTitle(String title) {
        this.title = title;
    }
    
    @Override
    public String getChartType() {
        return "饼状图";
    }
}
