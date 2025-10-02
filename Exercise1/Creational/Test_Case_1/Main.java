package Exercise1.Creational.Test_Case_1;

public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        logger1.log("Application started.");

        Logger logger2 = Logger.getInstance();
        logger2.log("Performing some operations.");

        if (logger1 == logger2) {
            System.out.println("Both logger1 and logger2 are the same instance.");
        }
    }
}
