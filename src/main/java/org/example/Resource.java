package org.example;


import org.bson.types.ObjectId;

public class Resource {
    private ObjectId id;
    private String name;
    private String type;
    private String status;
    private String allocatedTo;

    // Default constructor
    public Resource() {}

    // Constructor for new resources (without ID)
    public Resource(String name, String type, String status, String allocatedTo) {
        this.name = name;
        this.type = type;
        this.status = status;
        this.allocatedTo = allocatedTo;
    }

    // Constructor with all fields
    public Resource(ObjectId id, String name, String type, String status, String allocatedTo) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.status = status;
        this.allocatedTo = allocatedTo;
    }

    // Getters and Setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAllocatedTo() { return allocatedTo; }
    public void setAllocatedTo(String allocatedTo) { this.allocatedTo = allocatedTo; }

    @Override
    public String toString() {
        return "ID: " + id +
                "\n  Name: " + name +
                "\n  Type: " + type +
                "\n  Status: " + status +
                "\n  Allocated To: " + allocatedTo +
                "\n" + "─".repeat(40);
    }
}
