public class DryExample {
    public static final String CONNECTION_STRING = "Server=myServer;Database=myDb;User Id=myUser;Password=myPass;";


    public void log(String level, String message) {
        System.out.println(level + ": " + message);
    }
}

class DatabaseService {
    public void connect() {
        String conn = DryExample.CONNECTION_STRING;
        System.out.println("Connecting with: " + conn);
    }
}