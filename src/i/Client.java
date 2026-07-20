package i;

public class Client {
    public static void main(String[] args) {
        EncryptFacade facade = new EncryptFacade();
        facade.fileEncrypt("src/i/source.txt", "src/i/encrypted.txt");
    }
}
