package sandbox;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        System.out.println(buildGreeting(args));
    }

    static String buildGreeting(String[] args) {
        if (args.length == 0) {
            return "Hello from java-sandbox.";
        }

        return "Hello, " + String.join(" ", args) + ".";
    }
}