
public class NumberConverter {

    private static final String[] UNITS = {
            "", "бир", "эки", "үч", "төрт",
            "беш", "алты", "жети", "сегиз", "тогуз"
    };

    private static final String[] TEENS = {
            "он", "он бир", "он эки", "он үч", "он төрт",
            "он беш", "он алты", "он жети", "он сегиз", "он тогуз"
    };

    private static final String[] TENS = {
            "", "он", "жыйырма", "отуз", "кырк",
            "элүү", "алтымыш", "жетимиш", "сексен", "токсон"
    };


    // Check if the number is within the allowed range
    public static boolean validateInput(long number) {
        return number >= 0 && number <= 1000000;
    }


    // Main conversion method
    public static String convertNumber(long number) {

        if (number == 0) {
            return "нөл";
        }

        if (number == 1000000) {
            return "бир миллион";
        }

        String result = "";

        // Convert thousands
        if (number >= 1000) {

            int thousands = (int) (number / 1000);

            result += convertThreeDigits(thousands) + " миң ";

            number %= 1000;
        }

        // Convert remaining hundreds, tens and units
        if (number > 0) {
            result += convertThreeDigits((int) number);
        }

        return result.trim();
    }


    // Convert numbers from 1 to 9
    public static String convertUnits(int number) {
        if (number >= 1 && number <= 9) {
            return UNITS[number];
        }

        return "";
    }


    // Convert numbers from 10 to 19
    public static String convertTeens(int number) {
        if (number >= 10 && number <= 19) {
            return TEENS[number - 10];
        }

        return "";
    }


    // Convert tens
    public static String convertTens(int number) {
        if (number >= 20 && number <= 99) {

            int tens = number / 10;
            int units = number % 10;

            String result = TENS[tens];

            if (units > 0) {
                result += " " + convertUnits(units);
            }

            return result;
        }

        return "";
    }


    // Convert hundreds
    public static String convertHundreds(int number) {

        if (number >= 100 && number <= 999) {

            int hundreds = number / 100;
            int remainder = number % 100;

            String result;

            if (hundreds == 1) {
                result = "жүз";
            } else {
                result = convertUnits(hundreds) + " жүз";
            }

            if (remainder > 0) {
                result += " " + convertTwoDigits(remainder);
            }

            return result;
        }

        return "";
    }


    // Convert numbers from 0 to 99
    public static String convertTwoDigits(int number) {

        if (number == 0) {
            return "";
        }

        if (number < 10) {
            return convertUnits(number);
        }

        if (number < 20) {
            return convertTeens(number);
        }

        return convertTens(number);
    }


    // Convert numbers from 0 to 999
    public static String convertThreeDigits(int number) {

        if (number == 0) {
            return "";
        }

        if (number < 100) {
            return convertTwoDigits(number);
        }

        return convertHundreds(number);
    }


    // Convert thousands
    public static String convertThousands(int number) {

        if (number < 1000 || number > 999999) {
            return "";
        }

        int thousands = number / 1000;
        int remainder = number % 1000;

        String result = convertThreeDigits(thousands) + " миң";

        if (remainder > 0) {
            result += " " + convertThreeDigits(remainder);
        }

        return result;
    }


    // Convert millions
    public static String convertMillions(int number) {

        if (number == 1000000) {
            return "бир миллион";
        }

        return "";
    }
}
