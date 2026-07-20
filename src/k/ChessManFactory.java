package k;

import java.util.Hashtable;

public class ChessManFactory {
    private static ChessManFactory instance = new ChessManFactory();
    private Hashtable<String, ChessMan> ht = new Hashtable<String, ChessMan>();

    private ChessManFactory() {
        ht.put("black", new BlackChessMan());
        ht.put("red", new RedChessMan());
    }

    public static ChessManFactory getInstance() {
        return instance;
    }

    public ChessMan getChessMan(String color) {
        return ht.get(color);
    }

    public int getChessManCount() {
        return ht.size();
    }
}
