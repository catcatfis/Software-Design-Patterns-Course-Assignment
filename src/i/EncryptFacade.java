package i;

public class EncryptFacade {
    FileReader reader=new FileReader();
    CipherMachine cipher=new CipherMachine();
    FileWriter writer=new FileWriter();
    EncryptFacade() {
    }
    public void fileEncrypt(String fileNameSrc, String fileNameDes) {
        String plainText=reader.read(fileNameSrc);
        String encryptText=cipher.encrypt(plainText);
        writer.write(encryptText, fileNameDes);
    }
}
