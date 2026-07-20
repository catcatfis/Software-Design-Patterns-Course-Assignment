package a;

/**
 * 图表接口 - 定义所有图表类型的通用行为
 */
public interface Chart {
    /**
     * 显示图表
     */
    void display();
    
    /**
     * 将图表保存到文件
     * @param filename 要保存的文件名
     */
    void save(String filename);
    
    /**
     * 设置图表标题
     * @param title 图表标题
     */
    void setTitle(String title);
    
    /**
     * 获取图表类型名称
     * @return 图表类型名称
     */
    String getChartType();
}