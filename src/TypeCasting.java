public class TypeCasting {
    public static void main(String[] args) {

        double a = 5; // Неявное приведение: инт автоматически преобразуется в дабл

        int b = (int) 9.99; // Явное приведение: дробная часть отбрасывается

        long c = Math.round(9.99); // Округление числа до ближайшего целого

        int d = 5 / 2; // Целочисленное деление

        double e = 5 / 2.0; // Дробное деление

        System.out.println("Неявное приведение: " + a);
        System.out.println("Явное приведение: " + b);
        System.out.println("Math.round: " + c);
        System.out.println("5 / 2 = " + d);
        System.out.println("5 / 2.0 = " + e);
    }
}