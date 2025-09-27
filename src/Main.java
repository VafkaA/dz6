import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //1: Чётность числа
    public static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        } else return false;
    }

    //2: Максимум из трёх
    public static int max3(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    //3: Модуль числа (перегрузка)
    public static int abs(int x) {
        return Math.abs(x);
    }

    public static double abs(double x) {
        return Math.abs(x);
    }

    //4: Безопасное деление
    public static int safeDivide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("На ноль делить нельзя");
        } else return a / b;
    }

    //5: Сумма массива
    public static int sum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = arr[i] + sum;
        }
        return sum;
    }

    //6: Подсчёт положительных
    public static int countPositive(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                sum = arr[i] + sum;
            }
        }
        return sum;
    }

    //7: Вар-аргс сумма
    public static long sum(long... nums) {
        int sum = 0;
        for (long num : nums) {
            sum += num;
        }
        return sum;
    }

    //8: Палиндром для числа
    public static boolean isNumericPalindrome(int n) {
        int original = n;
        int c = 0;
        while (n > 0) {
            c = c * 10 + n % 10;
            n = n / 10;
        }
        if (original == c) {
            System.out.println("Данное число палиндром");
            return true;
        } else {
            System.out.println("Данное число не палиндром");
            return false;
        }
    }

    //9: НОД (алгоритм Евклида)
    public static int gcd(int a, int b) {
        int c = 0;
        while (a != 0 && b != 0) {
            if (a > b)
                a = a % b;
            else
                b = b % a;
        }
        return a + b;
    }

    //10: Простота числа
    public static boolean isPrime(int n) {
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
//                System.out.println("Данное число не простое");
                return false;
            }
        }
//                System.out.println("Данное число простое");
        return true;
    }

    //11: Композиция — сумма простых в диапазоне
    public static int sumPrimes(int from, int to) {
        int sum = 0;
        for (int i = from; i <= to; i++) {
            if (isPrime(i)) {
                sum = sum + i;
            }
        }
        return sum;
    }

    //12: Нормализация массива
    public static int max(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static double[] normalize(int[] arr) {
        double[] norma = new double[arr.length];
        if (max(arr) == 0) {
            for (int i = 0; i < arr.length; i++) {
                norma[i] = 0.0;
            }
        } else {
            for (int i = 0; i < arr.length; i++) {
                norma[i] = (double) arr[i] / max(arr);
            }
        }
        return norma;
    }

    //13: Функция “сигнум”
    public static int sign(int x) {
        if (x > 0) return 1;
        else if (x == 0) return 0;
        else return -1;
    }

    //14: Валидатор пароля (композиция)
    public static boolean hasDigit(String s) { // числа
        if (s == null) return false;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasLetter(String s) { //буквы
        if (s == null) return false;
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isLongEnough(String s, int minLen) { // длина
        if (s != null && s.length() > minLen) {
            return true;
        } else return false;
    }

    public static boolean isStrongPassword(String s) {
        return hasDigit(s) && hasLetter(s) && isLongEnough(s, 5);
    }

    //15: Уникальные элементы
    public static int countUnique(int[] arr) {
        if (arr == null) return 0;
        int uniqueCount = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean Dulpicate = false;
            for (int j = 0; j < i; j++) {
                if (arr[j] == arr[i]) {
                    Dulpicate = true;
                    break;
                }
            }
            if (!Dulpicate) {
                uniqueCount++;
            }
        }
        return uniqueCount;
    }

    //16: Нормированная проверка e-mail (композиция строковых помощников)
    public static boolean hasExactlyOne(String s, char c) { // символ встречается в строке 1 раз
        if (s == null) return false;
        int count = 0;
        for (char ch : s.toCharArray()) {
            if (ch == c) count++;
        }
        return count == 1;
    }

    public static boolean hasAtLeast(String s, char c, int count) {
        if (s == null) return false;
        int least = 0;
        for (char ch : s.toCharArray()) {
            if (ch == c) least++;
            if (least >= count) return true;
        }
        return false;
    }

    public static boolean isValidEmailBasic(String s) {
        if (s == null || s.contains(" ")) return false; // нет пробелов и null-безопасность
        if (!hasExactlyOne(s, '@')) return false;
        int atIndex = s.indexOf('@');
        if (atIndex == s.length() - 1) return false;
        String part = s.substring(atIndex + 1);
        if (!hasAtLeast(part, '.', 1)) return false;
        return true;
    }
    // строки.
    //1.
    public static String reverse(String s){
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }
    //2.
    public static int countWords(String s){
        if (s == null) return 0;
         String [] words = s.trim().split("\\s+");
         return words.length;
    }
    //3.
    public static String squeezeSpaces(String s){
        return s.replaceAll("\\s+", " ").trim();
    }
    // 4.
    public static boolean startsWithIgnoreCase(String s, String prefix){
        if (s == null || prefix == null) return false;
        String nachalo = s.substring(0, prefix.length());
        return nachalo.equalsIgnoreCase(prefix);
    }
    // 5.
    public static String longestToken(String s){
        if (s == null) return null;
        String[] tokens = s.trim().split("\\s+");
        String max = "";
        for (String token: tokens){
            if (token.length() > max.length()) {
                max = token;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        //1: Чётность числа
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        /*
       System.out.println("Введите число");
       int chislo = sc.nextInt();
       if(isEven(chislo)){
           System.out.println();
       } else {
           System.out.println();
       }*/
        //2: Максимум из трёх
/*        System.out.println("Введите число 1");
        int a = sc.nextInt();
        System.out.println("Введите число 2");
        int b = sc.nextInt();
        System.out.println("Введите число 3");
        int c = sc.nextInt();
        int max = max3(a, b, c);
        System.out.println("Наибольшее число " + max);*/
        //3: Модуль числа (перегрузка)
        /*System.out.println("Введите число ");
        int a = sc.nextInt();
        System.out.println("Введите число ");
        double a1 = sc.nextDouble();
        System.out.println("Модуль числа " + a + " = " + abs(a));
        System.out.println("Модуль числа " + a1 + " = " + abs(a1));*/
        //4: Безопасное деление
/*        System.out.println("Введите число 1");
        int a = sc.nextInt();
        System.out.println("Введите число 2");
        int b = sc.nextInt();
        System.out.println(safeDivide(a, b));*/
        //5: Сумма массива
/*        System.out.println("Сколько элементов в массиве ");
        int chislo = sc.nextInt();
        int [] arr = new int[chislo];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(0, 100);
            System.out.println(i + " число " +  arr[i]);
        }
        System.out.println("Сумма массива " + sum(arr));*/
        //6: Подсчёт положительных
/*        System.out.println("Сколько элементов в массиве ");
        int chislo = sc.nextInt();
        int [] arr = new int[chislo];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(-100, 100);
            System.out.println(i + " число " +  arr[i]);
        }
        System.out.println("Сумма массива " + countPositive(arr));*/
        //7: Вар-аргс сумма
        /*        System.out.println(sum(1, 2, 3));*/
        //8: Палиндром для числа
/*        System.out.println("Введите число");
        int a = sc.nextInt();
        System.out.println(isNumericPalindrome(a));*/
        //9: НОД (алгоритм Евклида)
/*        System.out.println("Введите 1 число");
        int a = sc.nextInt();
        System.out.println("Введите 2 число");
        int b = sc.nextInt();
        System.out.println(gcd(a, b));*/
        //10: Простота числа
/*        System.out.println("Введите число");
        int a = sc.nextInt();
        System.out.println(isPrime(a));*/
        //11: Композиция — сумма простых в диапазоне
/*        System.out.println("Введите первое число ");
        int a = sc.nextInt();
        System.out.println("Введите второе число ");
        int b = sc.nextInt();
        System.out.println("Сумма простых чисел = " + sumPrimes(a,b));*/
        //12: Нормализация массива
/*        System.out.println("Сколько элементов массива ");
        int chislo = sc.nextInt();
        int [] arr = new int[chislo];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(0, 10);
            System.out.println(i + " число " +  arr[i]);
        }
        System.out.println("Нормализация массива " + Arrays.toString(normalize(arr)));*/
        //13: Функция “сигнум”
/*        System.out.println("Введите число ");
        int x = sc.nextInt();
        System.out.println(sign(x));*/
        //14: Валидатор пароля (композиция)
/*        System.out.println("Введите пароль ");
        String password = sc.nextLine();
        System.out.println("Это сложный пароль? " + isStrongPassword(password));
        System.out.println("Есть цифры? " + hasDigit(password));
        System.out.println("Есть буквы? " + hasLetter(password));
        System.out.println("он необходимой длины? " + isLongEnough(password,5));*/
        //15: Уникальные элементы
/*            System.out.println("Сколько элементов массива ");
           int chislo = sc.nextInt();
            int[] arr = new int[chislo];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = r.nextInt(0, 10);
                System.out.println(i + " число " + arr[i]);
            }
            System.out.println("Уникальных элементов массива = " + countUnique(arr));*/
        //16: Нормированная проверка e-mail (композиция строковых помощников)
/*        System.out.println("Введите email ");
        String email = sc.nextLine();
        System.out.println(isValidEmailBasic(email));*/

        //Строка-1: Инвертировать строку
/*        System.out.println("Введите строку ");
        String str = sc.nextLine();
        System.out.println(reverse(str));*/

/*        Строка-2: Подсчёт слов*/
/*        System.out.println("Введите строку ");
        String str = sc.nextLine();
        System.out.println(countWords(str));*/

        //Строка-3: Удалить повторы пробелов
/*        System.out.println("Введите строку ");
        String str = sc.nextLine();
        System.out.println(squeezeSpaces(str));*/

        /*Строка-4: Проверка префикса/суффикса без учёта регистра
    Сигнатура: public static boolean startsWithIgnoreCase(String s, String prefix)
    Описание: true, если s начинается с prefix (ignoring case).
    Критерий: null-безопасность.*/
/*        System.out.println("Введите строку ");
        String str = sc.nextLine();
        System.out.println("Введите префикс ");
        String prefiks = sc.next();
        System.out.println(startsWithIgnoreCase(str, prefiks));*/

    }
}
