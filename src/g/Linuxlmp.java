package g;

public class Linuxlmp extends Imagelmp {
    @Override
    public void doPaint(Matrix m) {
        System.out.println("[Linux] Drawing pixel matrix: " + m.getContent());
    }
}
