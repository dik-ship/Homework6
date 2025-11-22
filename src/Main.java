//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        for (int i = 1; i <= 10; i = i + 1) {
            System.out.println(i);
        }
        for (int i = 10; i >= 1; i = i - 1) {
            System.out.println(i);
        }
        for (int i = 0; i <= 17; i = i + 2) {
            System.out.println(i);
        }
        for (int i = 10; i >= -10; i = i - 1) {
            System.out.println(i);
        }
        for (int y = 1904; y <= 2096; y = y + 4) {
            System.out.println(y + " год является високосным");
        }
        for (int s = 7; s <= 98; s = s + 7) {
            System.out.println(s);
        }
        int money = 29000;
        int total = 0;
        int m = 1;
        for (; m <= 12; m++) {
            total = total + money;
            System.out.println("Месяц " + m + " сумма накоплений равна " + total + " рублей");
        }
        int dollars = 29000;
        int all = 0;
        int n = 1;
        for (; n <= 12; n++) {
            total = total + total/100;
            total = total + money;
            System.out.println("Месяц " + n + " сумма накоплений равна " + total + " рублей");
        }
        int number = 2;
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + "*" + i + "= " + number * i);
        }
    }
}