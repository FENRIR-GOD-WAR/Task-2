public class Main {
    public static void main(String[] args) {
        int InitinalBalance = 10_000;
        int addend = 1700;

        int bonus = 0;
        if (addend > 1000) {
            bonus = addend / 100;
        }
        int FinalBalance = InitinalBalance + addend + bonus;
        System.out.println("Итоговый счет: " + FinalBalance);
        System.out.println("Бонус:" + bonus);
    }
}
