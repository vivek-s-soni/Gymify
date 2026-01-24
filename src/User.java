import java.time.LocalDate;

public class User {
    private int userId;
    private String name;
    private String email;
    private String password;
    private int age;
    private String gender;
    private float height;
    private float weight;
    private String goal;
    private String uphone;
    private String gymName;
    private String userAddress;
    private String membershipStatus;
    private String membershipType;
    private LocalDate membershipStartDate;
    private float BMI;
    private LocalDate membershipEndDate;
    private Double price;
    private String level;
    private String Disease;
    private String DiseaseType;
    // Default constructor
    public User() {
    }

    // Setters
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }


    public void setGymName(String gymName) {
        this.gymName = gymName;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }

    public void setMembershipStatus(String membershipStatus) {
        this.membershipStatus = membershipStatus;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public void setMembershipStartDate(LocalDate membershipStartDate) {
        this.membershipStartDate = membershipStartDate;
    }

    public void setBMI(float BMI) {
        this.BMI = BMI;
    }

    public void setMembershipEndDate(LocalDate membershipEndDate) {
        this.membershipEndDate = membershipEndDate;
    }

    public void setUphone(String uphone) {
        this.uphone = uphone;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setDisease(String disease) {
        Disease = disease;
    }

    public void setDiseaseType(String diseaseType) {
        DiseaseType = diseaseType;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public float getHeight() {
        return height;
    }

    public float getWeight() {
        return weight;
    }

    public String getGoal() {
        return goal;
    }

    public String getUphone() {
        return uphone;
    }

    public String getGymName() {
        return gymName;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public String getMembershipStatus() {
        return membershipStatus;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public LocalDate getMembershipStartDate() {
        return membershipStartDate;
    }

    public float getbmi() {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than zero to calculate BMI.");
        }
        float heightInMeters = height / 100.0f;
        BMI = weight / (heightInMeters * heightInMeters);
        return BMI;
    }

    public LocalDate updateMembershipEndDate(LocalDate membership_StartDate, String membership_Type) {
        if (membership_StartDate == null || membership_Type == null) {
            throw new IllegalStateException("Start date or membership type is not set.");
        }

        switch (membershipType.toLowerCase()) {
            case "silver":
                membershipEndDate = membership_StartDate.plusMonths(3);
                break;
            case "gold":
                membershipEndDate = membership_StartDate.plusMonths(6);
                break;
            case "diamond":
                membershipEndDate = membership_StartDate.plusMonths(12);
                break;
            default:
                System.out.println("Invalid membership type: " + membership_Type);
        }

        return membershipEndDate;
    }

    public LocalDate getMembershipEndDate() {
        return membershipEndDate;
    }

    public Double getPrice() {
        return price;
    }

    public String getLevel() {
        return level;
    }

    public String getDisease() {
        return Disease;
    }

    public String getDiseaseType() {
        return DiseaseType;
    }

    @Override
    public String toString() {
        return "\n========== PERSONAL DETAILS ==========\n" +
                "User ID           : " + userId + "\n" +
                "Name              : " + name + "\n" +
                "Age               : " + age + "\n" +
                "Gender            : " + gender + "\n" +
                "Email             : " + email + "\n" +
                "Phone             : " + uphone + "\n" +

                "\n========== CONTACT DETAILS ==========\n" +
                "Address           : " + userAddress + "\n" +
                "Gym Name          : " + gymName + "\n" +

                "\n========== MEMBERSHIP DETAILS ==========\n" +
                "Membership Type   : " + membershipType + "\n" +
                "Status            : " + membershipStatus + "\n" +
                "Start Date        : " + membershipStartDate + "\n" +
                "End Date          : " + membershipEndDate + "\n" +
                "Price             : ₹" + (price != null ? price : "N/A") + "\n" +

                "\n========== FITNESS DETAILS ==========\n" +
                "Height (cm)       : " + height + "\n" +
                "Weight (kg)       : " + weight + "\n" +
                "BMI               : " + String.format("%.2f", getbmi()) + "\n" +
                "Goal              : " + goal + "\n" +
                "Fitness Level     : " + level + "\n" +
                "Health Condition  : " + Disease + (DiseaseType != null ? " (" + DiseaseType + ")" : "") + "\n";
    }

}
