package g;

public class PNGImage extends Image {
    @Override
    protected Matrix parseMatrix(String fileName) {
        System.out.println("[PNG] Parsing file: " + fileName + ", convert PNG format to pixel matrix");
        return new Matrix("PNG-" + fileName);
    }
}
