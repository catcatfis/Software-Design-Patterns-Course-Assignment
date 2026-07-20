package g;

public class Unixlmp extends Imagelmp {
    @Override
    public void doPaint(Matrix m) {
        System.out.println("[UNIX] Drawing pixel matrix: " + m.getContent());
    }
}
