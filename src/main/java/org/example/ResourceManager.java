package org.example;

import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Scanner;

import static com.mongodb.client.model.Updates.*;

public class ResourceManager {
    private MongoCollection<Document> collection;
    private Scanner scanner;

    public ResourceManager() {
        this.collection = DatabaseConnection.getCollection();
        this.scanner = new Scanner(System.in);
    }

    // CREATE: Add a new resource
    public void addResource() {
        System.out.println("\n🎯 --- Add New Resource ---");
        try {
            System.out.print("Enter Resource Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Resource Type (e.g., Laptop, Conference Room, Vehicle): ");
            String type = scanner.nextLine();

            System.out.print("Enter Status (Available, Allocated, Under Maintenance): ");
            String status = scanner.nextLine();

            System.out.print("Enter Allocated To (or 'None'): ");
            String allocatedTo = scanner.nextLine();

            // Create document
            Document resource = new Document("name", name)
                    .append("type", type)
                    .append("status", status)
                    .append("allocated_to", allocatedTo.equalsIgnoreCase("none") ? "None" : allocatedTo);

            // Insert into database
            collection.insertOne(resource);
            System.out.println("✅ Resource added successfully with ID: " + resource.getObjectId("_id"));

        } catch (Exception e) {
            System.out.println("❌ Error adding resource: " + e.getMessage());
        }
    }

    // READ: View all resources
    public void viewAllResources() {
        System.out.println("\n📋 --- All Resources ---");
        try {
            FindIterable<Document> resources = collection.find();
            MongoCursor<Document> cursor = resources.iterator();

            if (!cursor.hasNext()) {
                System.out.println("📭 No resources found in the database.");
                return;
            }

            int count = 0;
            while (cursor.hasNext()) {
                Document doc = cursor.next();
                System.out.println("ID: " + doc.getObjectId("_id"));
                System.out.println("  Name: " + doc.getString("name"));
                System.out.println("  Type: " + doc.getString("type"));
                System.out.println("  Status: " + doc.getString("status"));
                System.out.println("  Allocated To: " + doc.getString("allocated_to"));
                System.out.println("─".repeat(40));
                count++;
            }
            cursor.close();
            System.out.println("Total resources: " + count);

        } catch (Exception e) {
            System.out.println("Error reading resources: " + e.getMessage());
        }
    }
    // UPDATE: Update a resource
    public void updateResource() {
        System.out.println("\n--- Update Resource ---");
        try {
            System.out.print("Enter the Resource ID to update: ");
            String idInput = scanner.nextLine();
            // Validate ObjectId format
            ObjectId resourceId;
            try {
                resourceId = new ObjectId(idInput);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: Invalid Resource ID format.");
                return;
            }

            // Check if resource exists
            Document existingResource = collection.find(Filters.eq("_id", resourceId)).first();
            if (existingResource == null) {
                System.out.println(" Error: Resource ID not found.");
                return;
            }

            System.out.println("💡 Leave field blank to keep the current value.");

            System.out.print("Enter new Resource Name [" + existingResource.getString("name") + "]: ");
            String newName = scanner.nextLine();

            System.out.print("Enter new Resource Type [" + existingResource.getString("type") + "]: ");
            String newType = scanner.nextLine();

            System.out.print("Enter new Status [" + existingResource.getString("status") + "]: ");
            String newStatus = scanner.nextLine();

            System.out.print("Enter new 'Allocated To' [" + existingResource.getString("allocated_to") + "]: ");
            String newAllocatedTo = scanner.nextLine();

            // Build update document
            Document updateFields = new Document();
            if (!newName.isEmpty()) updateFields.append("name", newName);
            if (!newType.isEmpty()) updateFields.append("type", newType);
            if (!newStatus.isEmpty()) updateFields.append("status", newStatus);
            if (!newAllocatedTo.isEmpty()) updateFields.append("allocated_to", newAllocatedTo);

            if (!updateFields.isEmpty()) {
                UpdateResult result = collection.updateOne(
                        Filters.eq("_id", resourceId),
                        new Document("$set", updateFields)
                );

                if (result.getModifiedCount() > 0) {
                    System.out.println("✅ Resource updated successfully!");
                } else {
                    System.out.println("💡 No changes made to the resource.");
                }
            } else {
                System.out.println("💡 No fields to update.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error updating resource: " + e.getMessage());
        }
    }

    // DELETE: Delete a resource
    public void deleteResource() {
        System.out.println("\n🗑️ --- Delete Resource ---");
        try {
            System.out.print("Enter the Resource ID to delete: ");
            String idInput = scanner.nextLine();

            ObjectId resourceId;
            try {
                resourceId = new ObjectId(idInput);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Error: Invalid Resource ID format.");
                return;
            }

            // Confirm deletion
            System.out.print("⚠️ Are you sure you want to delete this resource? (yes/no): ");
            String confirmation = scanner.nextLine();

            if (confirmation.equalsIgnoreCase("yes")) {
                DeleteResult result = collection.deleteOne(Filters.eq("_id", resourceId));
                if (result.getDeletedCount() > 0) {
                    System.out.println("✅ Resource deleted successfully!");
                } else {
                    System.out.println("❌ Error: Resource ID not found.");
                }
            } else {
                System.out.println("💡 Deletion cancelled.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error deleting resource: " + e.getMessage());
        }
    }

    // Display menu
    public void showMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("🚀 RESOURCE ALLOCATION MANAGER");
            System.out.println("=".repeat(50));
            System.out.println("1. ➕ Add New Resource");
            System.out.println("2. 👁️ View All Resources");
            System.out.println("3. ✏️ Update Resource");
            System.out.println("4. 🗑️ Delete Resource");
            System.out.println("5. 🚪 Exit");
            System.out.println("=".repeat(50));
            System.out.print("Please choose an option (1-5): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addResource();
                    break;
                case "2":
                    viewAllResources();
                    break;
                case "3":
                    updateResource();
                    break;
                case "4":
                    deleteResource();
                    break;
                case "5":
                    System.out.println("👋 Thank you for using Resource Allocation Manager. Goodbye!");
                    return;
                default:
                    System.out.println("❌ Invalid choice. Please enter a number between 1-5.");
            }
        }
    }
}
