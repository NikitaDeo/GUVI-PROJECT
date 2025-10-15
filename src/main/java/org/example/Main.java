package org.example;
public class Main {
    public static void main(String[] args) {
        try {
            // Connect to database
            DatabaseConnection.connect();

            // Initialize resource manager and show menu
            ResourceManager manager = new ResourceManager();
            manager.showMenu();

        } catch (Exception e) {
            System.out.println("❌ Application error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close database connection
            DatabaseConnection.close();
        }
    }
}