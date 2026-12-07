package com.example.week09;

public class Week09Launcher {

    public static void main(String[] args) {
        String activity = args.length > 0 ? args[0].trim() : System.getProperty("activity", "").trim();

        switch (activity) {
            case "1" -> FreezeDemo.main(new String[0]);
            case "2" -> TaskDemo.main(new String[0]);
            case "3" -> ProgressDemo.main(new String[0]);
            case "4" -> ServiceDemo.main(new String[0]);
            default -> printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage (Maven): mvn javafx:run -Djavafx.mainClass=com.example.week09.Week09Launcher -Dactivity=<1|2|3|4>");
    }
}

