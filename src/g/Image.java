package g;


public abstract class Image {
    protected Imagelmp imageImp;

    public void setImageImp(Imagelmp imageImp) {
        this.imageImp = imageImp;
    }

    public void parseFile(String fileName) {
        Matrix m = parseMatrix(fileName);
        imageImp.doPaint(m);
    }
    protected abstract Matrix parseMatrix(String fileName);
}
