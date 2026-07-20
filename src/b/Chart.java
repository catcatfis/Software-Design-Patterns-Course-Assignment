package b;
public interface Chart {
    void display();

    void save(String filename);

    void setTitle(String title);

    String getChartType();
}
