import java.io.*;

public class FileUtil {

    public static void save(Account acc) throws Exception {
        ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream("account.txt"));
        out.writeObject(acc);
        out.close();
    }

    public static Account load() throws Exception {
        ObjectInputStream in =
                new ObjectInputStream(new FileInputStream("account.txt"));
        Account acc = (Account) in.readObject();
        in.close();
        return acc;
    }
}