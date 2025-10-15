package org.example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class DatabaseConnection {
    private static MongoClient mongoClient;
    private static MongoDatabase database;
    private static MongoCollection<Document> collection;

    // For local MongoDB
    private static final String LOCAL_CONNECTION_STRING = "mongodb://localhost:27017/";

    // For MongoDB Atlas (replace with your actual connection string)
    // private static final String ATLAS_CONNECTION_STRING = "mongodb+srv://username:password@cluster.mongodb.net/";

    public static void connect() {
        try {
            // For local MongoDB
            mongoClient = MongoClients.create(LOCAL_CONNECTION_STRING);

            // For MongoDB Atlas, use this instead:
            // mongoClient = MongoClients.create(ATLAS_CONNECTION_STRING);

            database = mongoClient.getDatabase("resource_db");
            collection = database.getCollection("resources");

            System.out.println("✅ Connected to MongoDB successfully!");
            System.out.println("📊 Database: " + database.getName());
            System.out.println("📄 Collection: " + collection.getNamespace());

        } catch (Exception e) {
            System.out.println("❌ Failed to connect to MongoDB: " + e.getMessage());
            System.out.println("💡 Make sure MongoDB is running on localhost:27017");
            System.exit(1);
        }
    }

    public static MongoCollection<Document> getCollection() {
        return collection;
    }

    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("🔌 MongoDB connection closed.");
        }
    }
}
