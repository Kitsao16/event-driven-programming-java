package com.example.week07;

public class Week07Launcher {

    public static void main(String[] args) {
        String activity = args.length > 0 ? args[0].trim() : System.getProperty("activity", "").trim();

        switch (activity) {
            case "1" -> EventPropagationDemo.main(new String[0]);
            case "2" -> MouseKeyDemo.main(new String[0]);
            case "3" -> DragDropDemo.main(new String[0]);
            case "4" -> CustomEventDemo.main(new String[0]);
            default -> printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage (Maven): mvn javafx:run -Djavafx.mainClass=com.example.week07.Week07Launcher -Dactivity=<1|2|3|4>");
        System.out.println("Usage (IDE): pass one argument: 1, 2, 3, or 4");
    }
}

