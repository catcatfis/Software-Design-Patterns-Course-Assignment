package g;

public class JPGImage extends Image {
    @Override
    protected Matrix parseMatrix(String fileName) {
        System.out.println("[JPG] Parsing file: " + fileName + ", convert JPG format to pixel matrix");
        return new Matrix("JPG-" + fileName);
    }
}
