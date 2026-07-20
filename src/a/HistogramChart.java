package a;

/**
 * 直方图实现
 */
public class HistogramChart implements Chart {
    private String title = "Histogram Chart";
    
    @Override
    public void display() {
        System.out.println("正在显示直方图: " + title);
        System.out.println("绘制直方图数据...");
    }
    
    @Override
    public void save(String filename) {
        System.out.println("正在将直方图保存到文件: " + filename + ".histogram");
    }
    
    @Override
    public void setTitle(String title) {
        this.title = title;
    }
    
    @Override
    public String getChartType() {
        return "直方图";
    }
}