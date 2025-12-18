public class Sum {

    public static void main(String[] args) {
        double sum = 0;

        if (args.length == 0) {
            System.out.println("Сумма: 0");
            return;
        }

        for (String arr : args)
            try {
                double currentNumber = Double.parseDouble(arr);
                sum = sum + currentNumber;
            } catch (NumberFormatException ignored) {
            }
        System.out.println(sum);
    }
}