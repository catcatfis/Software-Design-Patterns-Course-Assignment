package g;

public class Windowslmp extends Imagelmp {
    @Override
    public void doPaint(Matrix m) {
        System.out.println("[Windows] Drawing pixel matrix: " + m.getContent());
    }
}
