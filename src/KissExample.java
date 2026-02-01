public class KissExample {
    public void processNumbers(int[] numbers) {
        if (numbers == null || numbers.length == 0) return;

        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }

    public int divide(int a, int b) {
        return (b == 0) ? 0 : a / b;
    }
}