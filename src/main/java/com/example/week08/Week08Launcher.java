package com.example.week08;

public class Week08Launcher {

    public static void main(String[] args) {
        String activity = args.length > 0 ? args[0].trim() : System.getProperty("activity", "").trim();

        switch (activity) {
            case "2" -> ListenerDemo.main(new String[0]);
            case "3" -> UnidirectionalDemo.main(new String[0]);
            case "4" -> BidirectionalDemo.main(new String[0]);
            case "5" -> ReactiveFormApp.main(new String[0]);
            default -> printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage (Maven): mvn javafx:run -Djavafx.mainClass=com.example.week08.Week08Launcher -Dactivity=<2|3|4|5>");
        System.out.println("Activity 1 is the Person model class and is referenced by other activities.");
    }
}

