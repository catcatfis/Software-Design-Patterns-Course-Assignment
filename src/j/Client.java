package j;

public class Client {
    public static void main(String[] args) {
        AbstractFile folder1 = new Folder("我的文档");
        AbstractFile folder2 = new Folder("图片");
        AbstractFile folder3 = new Folder("视频");
        AbstractFile folder4 = new Folder("文章");
        AbstractFile img1 = new ImageFile("风景照.jpg");
        AbstractFile img2 = new ImageFile("合影.png");
        AbstractFile text1 = new TextFile("笔记.txt");
        AbstractFile video1 = new VideoFile("电影.mp4");
        folder2.add(img1);
        folder2.add(img2);
        folder3.add(video1);
        folder4.add(text1);
        folder1.add(folder2);
        folder1.add(folder3);
        folder1.add(folder4);
        System.out.println("=== 对整个文件夹杀毒 ===");
        folder1.killVirus();
        System.out.println();
        System.out.println("=== 对单个文件杀毒 ===");
        text1.killVirus();
        img1.killVirus();
    }
}
