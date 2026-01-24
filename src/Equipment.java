import java.time.LocalDate;

public class Equipment {
    private int equipmentId;
    private int gid;                  // Admin ID reference
    private String equipmentName;
    private String category;          // Cardio, Strength, Flexibility
    private LocalDate purchaseDate;
    private int quantity;
    private Double price;
    private LocalDate warrantyEnd;
    private String location;          // e.g., Floor 1, Cardio Section

    // Default Constructor
    public Equipment() {}

    // Getters
    public int getEquipmentId() { return equipmentId; }
    public int getGid() { return gid; }
    public String getEquipmentName() { return equipmentName; }
    public String getCategory() { return category; }
    public LocalDate getPurchaseDate() { return purchaseDate; }
    public int getQuantity() { return quantity; }
    public Double getPrice() { return price; }
    public LocalDate getWarrantyEnd() { return warrantyEnd; }
    public String getLocation() { return location; }

    // Setters
    public void setEquipmentId(int equipmentId) { this.equipmentId = equipmentId; }
    public void setGid(int gid) { this.gid = gid; }
    public void setEquipmentName(String equipmentName) { this.equipmentName = equipmentName; }
    public void setCategory(String category) { this.category = category; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(Double price) { this.price = price; }
    public void setWarrantyEnd(LocalDate warrantyEnd) { this.warrantyEnd = warrantyEnd; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public String toString() {
        return "\n========== EQUIPMENT DETAILS ==========\n" +
                "Equipment ID : " + equipmentId + "\n" +
                "Admin ID     : " + gid + "\n" +
                "Name         : " + equipmentName + "\n" +
                "Category     : " + category + "\n" +
                "Purchase Date: " + purchaseDate + "\n" +
                "Quantity     : " + quantity + "\n" +
                "Price        : " + price + "\n" +
                "Warranty End : " + warrantyEnd + "\n" +
                "Location     : " + location + "\n";
    }
}
