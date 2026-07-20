package g;

public class Client {
    public static void main(String[] args) {
        Imagelmp windowsImp = new Windowslmp();
        Imagelmp linuxImp   = new Linuxlmp();
        Imagelmp unixImp    = new Unixlmp();
        Image bmpImage = new BMPImage();
        bmpImage.setImageImp(windowsImp);
        bmpImage.parseFile("photo.bmp");
        System.out.println("----------------------------");
        Image jpgImage = new JPGImage();
        jpgImage.setImageImp(linuxImp);
        jpgImage.parseFile("picture.jpg");
        System.out.println("----------------------------");
        Image gifImage = new GIFImage();
        gifImage.setImageImp(unixImp);
        gifImage.parseFile("animation.gif");
        System.out.println("----------------------------");
        Image pngImage = new PNGImage();
        pngImage.setImageImp(windowsImp);
        pngImage.parseFile("screenshot.png");
        System.out.println("----------------------------");
        Image img = new BMPImage();
        img.setImageImp(linuxImp);
        img.parseFile("test.bmp");
        System.out.println("----------------------------");
        img.setImageImp(linuxImp);
        Image pngImg = new PNGImage();
        pngImg.setImageImp(linuxImp);
        pngImg.parseFile("logo.png");
    }
}
