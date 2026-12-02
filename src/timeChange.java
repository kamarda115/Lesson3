public class timeChange {
    public static void main(String[] args) {
        int globalSeconds = 3725;
        int seconds = globalSeconds % 60;
        int minutes = (globalSeconds / 60) % 60;
        int hours = globalSeconds / 3600;
        System.out.printf("%02d:%02d:%02d", hours, minutes, seconds);
    }
}
