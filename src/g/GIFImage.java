package g;

public class GIFImage extends Image {
    @Override
    protected Matrix parseMatrix(String fileName) {
        System.out.println("[GIF] Parsing file: " + fileName + ", convert GIF format to pixel matrix");
        return new Matrix("GIF-" + fileName);
    }
}
