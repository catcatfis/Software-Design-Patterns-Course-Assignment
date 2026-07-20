package a;

/**
 * 饼图实现
 */
public class PieChart implements Chart {
    private String title = "Pie Chart";
    
    @Override
    public void display() {
        System.out.println("正在显示饼图: " + title);
        System.out.println("绘制饼图数据...");
    }
    
    @Override
    public void save(String filename) {
        System.out.println("正在将饼图保存到文件: " + filename + ".pie");
    }
    
    @Override
    public void setTitle(String title) {
        this.title = title;
    }
    
    @Override
    public String getChartType() {
        return "饼图";
    }
}