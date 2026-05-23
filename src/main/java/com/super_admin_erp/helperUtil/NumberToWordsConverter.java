package com.super_admin_erp.helperUtil;

public class NumberToWordsConverter {

    private static final String[] units = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
        "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] tens = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    public static String convert(long number) {
        if (number == 0) {
            return "Zero";
        }
        return convertToIndianSystem(number).trim();
    }

    private static String convertToIndianSystem(long number) {
        StringBuilder result = new StringBuilder();

        if (number / 10000000 > 0) {
            result.append(convertToIndianSystem(number / 10000000)).append(" Crore ");
            number %= 10000000;
        }

        if (number / 100000 > 0) {
            result.append(convertToIndianSystem(number / 100000)).append(" Lakh ");
            number %= 100000;
        }

        if (number / 1000 > 0) {
            result.append(convertToIndianSystem(number / 1000)).append(" Thousand ");
            number %= 1000;
        }

        if (number / 100 > 0) {
            result.append(convertToIndianSystem(number / 100)).append(" Hundred ");
            number %= 100;
        }

        if (number > 0) {
            if (number < 20) {
                result.append(units[(int) number]).append(" ");
            } else {
                result.append(tens[(int) number / 10]).append(" ");
                if ((number % 10) > 0) {
                    result.append(units[(int) number % 10]).append(" ");
                }
            }
        }

        return result.toString();
    }

    // For money with paise
    public static String convertAmount(double amount) {
        long rupees = (long) amount;
        long paise = Math.round((amount - rupees) * 100);

        StringBuilder sb = new StringBuilder();
        sb.append(convert(rupees)).append(" Rupees");

        if (paise > 0) {
            sb.append(" and ").append(convert(paise)).append(" Paise");
        }

        sb.append(" Only");
        return sb.toString().trim();
    }
}