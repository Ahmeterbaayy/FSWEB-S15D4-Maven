package org.example;

import java.util.Stack;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    /**
     * Stack veri yapısını kullanarak bir string'in palindrom olup olmadığını kontrol eder.
     * @param str kontrol edilecek string
     * @return palindrom ise true, değilse false
     */
    public static boolean checkForPalindrome(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        // String'i temizle: sadece alfanumerik karakterleri koru ve küçük harfe çevir
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase(Locale.ENGLISH);

        if (cleaned.isEmpty()) {
            return true;
        }

        Stack<Character> stack = new Stack<>();

        // Tüm karakterleri stack'e ekle (LIFO ile ters sırada çıkacak)
        for (int i = 0; i < cleaned.length(); i++) {
            stack.push(cleaned.charAt(i));
        }

        // Stack'ten ters sırada karakterleri çıkararak yeni string oluştur
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        // Orijinal ile ters çevrilmiş stringi karşılaştır
        return cleaned.equals(reversed.toString());
    }

    /**
     * Stack veri yapısını kullanarak ondalık sayıyı ikili sisteme çevirir.
     * @param decimal ondalık sayı
     * @return ikili sistemde string olarak sonuç
     */
    public static String convertDecimalToBinary(int decimal) {
        if (decimal == 0) {
            return "0";
        }

        Stack<Integer> stack = new Stack<>();

        // Decimal sayıyı 2'ye bölerek kalanları stack'e ekle
        while (decimal > 0) {
            stack.push(decimal % 2);
            decimal = decimal / 2;
        }

        // Stack'ten çıkararak binary string'i oluştur
        StringBuilder binary = new StringBuilder();
        while (!stack.isEmpty()) {
            binary.append(stack.pop());
        }

        return binary.toString();
    }
}