public class Main {
    public static void main(String[] args) {
        DryExample dry = new DryExample();
        dry.log("INFO", "DRY works!");

        KissExample kiss = new KissExample();
        kiss.processNumbers(new int[]{1, 2, 3});

        YagniExample yagni = new YagniExample("Dias", "ashimdias1@gmail.com");
        System.out.println("User: " + yagni.getName());
    }
}