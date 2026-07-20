package a;

/**
 * 折线图实现
 */
public class LineChart implements Chart {
    private String title = "Line Chart";
    
    @Override
    public void display() {
        System.out.println("正在显示折线图: " + title);
        System.out.println("绘制折线图数据...");
    }
    
    @Override
    public void save(String filename) {
        System.out.println("正在将折线图保存到文件: " + filename + ".line");
    }
    
    @Override
    public void setTitle(String title) {
        this.title = title;
    }
    
    @Override
    public String getChartType() {
        return "折线图";
    }
}