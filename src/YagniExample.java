public class YagniExample {
    private String name;
    private String email;

    public YagniExample(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }
}

class SimpleFileReader {
    public String readFile(String filePath) {
        return "Reading file content from " + filePath;
    }
}

class SimpleReport {
    public void generate() {
        System.out.println("Standard report generated.");
    }
}