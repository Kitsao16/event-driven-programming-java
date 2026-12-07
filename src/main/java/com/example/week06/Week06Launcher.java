package com.example.week06;

public class Week06Launcher {

    public static void main(String[] args) {
        String activity = args.length > 0 ? args[0].trim() : System.getProperty("activity", "").trim();
        activity = activity.toLowerCase();

        switch (activity) {
            case "1" -> Activity1FirstJavaFXWindow.main(new String[0]);
            case "2" -> Activity2LayoutDemo.main(new String[0]);
            case "4" -> FXMLApp.main(new String[0]);
            case "5" -> Activity5DashboardApp.main(new String[0]);
            default -> printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage (Maven): mvn javafx:run -Djavafx.mainClass=com.example.week06.Week06Launcher -Dactivity=<1|2|4|5>");
        System.out.println("Usage (IDE): pass one argument: 1, 2, 4, or 5");
        System.out.println("Note: Activity 3 is the Scene Builder design step and is represented by login.fxml.");
    }
}
