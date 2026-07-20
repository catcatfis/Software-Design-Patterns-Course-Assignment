package g;

public class BMPImage extends Image {
    @Override
    protected Matrix parseMatrix(String fileName) {
        System.out.println("[BMP] Parsing file: " + fileName + ", convert BMP format to pixel matrix");
        return new Matrix("BMP-" + fileName);
    }
}
