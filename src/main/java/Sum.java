public class Sum {

    public static void main(String[] args) {
        double sum = 0;

        if (args.length == 0) {
            System.out.println("Сумма: 0");
            return;
        }

        for (String arr : args) {
            String digits = extractDigitsRegex(arr);

            // Если строка содержит цифры
            if (!digits.isEmpty()) {
                try {
                    // Преобразуем в число и добавляем к сумме
                    double currentNumber = Double.parseDouble(digits);
                    sum = sum + currentNumber;
                } catch (NumberFormatException e) {
                    System.err.println("Не удалось преобразовать '" + digits + "'"); // на тот случай если всё же не удалось преобразовать
                }
            }
        }
        System.out.println(sum);
    }


    private static String extractDigitsRegex(String str) {
        if (str == null) {
            return "";
        }
        // Удаляем всё, кроме цифр
        return str.replaceAll("[^0-9]", "");
    }
}