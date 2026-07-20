package j;

public class ImageFile extends AbstractFile{
    private String name;
    public ImageFile(String name) {
        this.name = name;
    }
    @Override
    public void add(AbstractFile file) {
        throw new UnsupportedOperationException();
    }
    @Override
    public void remove(AbstractFile file) {
        throw new UnsupportedOperationException();
    }
    @Override
    public AbstractFile getChild(int i) {
        throw new UnsupportedOperationException();
    }
    @Override
    public void killVirus() {
        // 真正的杀毒操作
        System.out.println("对图像文件'" + name + "'进行杀毒");
    }
}
